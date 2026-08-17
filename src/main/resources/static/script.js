// ==========================================
// GLOBAL VARIABLES
// ==========================================

let currentUsername = "";

let currentRole = "";

let currentGameId = "";

let currentAttempt = 0;


// ==========================================
// SCREEN MANAGEMENT
// ==========================================

function hideAllScreens() {

    document
        .getElementById("loginScreen")
        .classList.add("hidden");

    document
        .getElementById("registerScreen")
        .classList.add("hidden");

    document
        .getElementById("homeScreen")
        .classList.add("hidden");

    document
        .getElementById("gameScreen")
        .classList.add("hidden");
}


function showLogin() {

    hideAllScreens();

    document
        .getElementById("loginScreen")
        .classList.remove("hidden");
}


function showRegister() {

    hideAllScreens();

    document
        .getElementById("registerScreen")
        .classList.remove("hidden");
}


// ==========================================
// LOGIN
// ==========================================

document
    .getElementById("loginForm")
    .addEventListener("submit", async function (event) {

        event.preventDefault();

        const username =
            document
                .getElementById("loginUsername")
                .value
                .trim();

        const password =
            document
                .getElementById("loginPassword")
                .value;


        try {

            const response =
                await fetch("/auth/login", {

                    method: "POST",

                    headers: {
                        "Content-Type":
                            "application/json"
                    },

                    body: JSON.stringify({
                        username: username,
                        password: password
                    })
                });


            const data =
                await response.json();


            if (!response.ok) {

                showMessage(
                    "loginMessage",
                    data.message ||
                    "Invalid username or password",
                    false
                );

                return;
            }


            // Save logged-in user

            currentUsername =
                data.username;

            currentRole =
                data.role;


            // Admin will be handled later

            if (currentRole === "ADMIN") {

                document
                    .getElementById("adminUsername")
                    .innerText = currentUsername;

                hideAllScreens();

                document
                    .getElementById("adminScreen")
                    .classList.remove("hidden");

                return;
            }


            // Player

            document
                .getElementById("homeUsername")
                .innerText =
                currentUsername;


            hideAllScreens();

            document
                .getElementById("homeScreen")
                .classList.remove("hidden");


        } catch (error) {

            console.error(error);

            showMessage(
                "loginMessage",
                "Unable to connect to server",
                false
            );
        }

    });


// ==========================================
// REGISTER
// ==========================================

document
    .getElementById("registerForm")
    .addEventListener("submit", async function (event) {

        event.preventDefault();


        const username =
            document
                .getElementById("registerUsername")
                .value
                .trim();

        const password =
            document
                .getElementById("registerPassword")
                .value;

        const confirmPassword =
            document
                .getElementById("confirmPassword")
                .value;


        // ------------------------------
        // Password confirmation
        // ------------------------------

        if (password !== confirmPassword) {

            showMessage(
                "registerMessage",
                "Passwords do not match",
                false
            );

            return;
        }


        try {

            const response =
                await fetch("/auth/register", {

                    method: "POST",

                    headers: {
                        "Content-Type":
                            "application/json"
                    },

                    body: JSON.stringify({
                        username: username,
                        password: password
                    })
                });


            const text =
                await response.text();


            if (!response.ok) {

                showMessage(
                    "registerMessage",
                    text ||
                    "Registration failed",
                    false
                );

                return;
            }


            showMessage(
                "registerMessage",
                "Registration successful! You can now login.",
                true
            );


            // Clear form

            document
                .getElementById("registerForm")
                .reset();


            // Automatically go to login

            setTimeout(() => {

                showLogin();

            }, 1200);


        } catch (error) {

            console.error(error);

            showMessage(
                "registerMessage",
                "Unable to connect to server",
                false
            );
        }

    });


// ==========================================
// START GAME
// ==========================================

async function startGame() {

    try {

        const response =
            await fetch(
                `/game/start?username=${encodeURIComponent(currentUsername)}`,
                {
                    method: "POST"
                }
            );


        const data =
            await response.json();


        if (!response.ok) {

            showMessage(
                "homeMessage",
                data.message ||
                "Unable to start game",
                false
            );

            return;
        }


        currentGameId =
            data.gameId;

        currentAttempt = 0;


        // Update username

        document
            .getElementById("gameUsername")
            .innerText =
            currentUsername;


        // Reset attempts

        document
            .getElementById("attempts")
            .innerText = "0";


        // Create empty board

        createBoard();


        // Enable guess controls

        document
            .getElementById("guessInput")
            .disabled = false;

        document
            .getElementById("guessButton")
            .disabled = false;


        document
            .getElementById("guessInput")
            .value = "";


        document
            .getElementById("gameMessage")
            .innerText =
            "Game started! Good luck.";


        // Show game screen ONLY NOW

        hideAllScreens();

        document
            .getElementById("gameScreen")
            .classList.remove("hidden");


        // Focus input

        document
            .getElementById("guessInput")
            .focus();


    } catch (error) {

        console.error(error);

        showMessage(
            "homeMessage",
            "Unable to connect to server",
            false
        );
    }
}


// ==========================================
// CREATE GAME BOARD
// ==========================================

function createBoard() {

    const board =
        document.getElementById("board");


    board.innerHTML = "";


    for (let row = 0; row < 5; row++) {

        const rowElement =
            document.createElement("div");

        rowElement.className = "row";


        for (let col = 0; col < 5; col++) {

            const cell =
                document.createElement("div");

            cell.className = "cell";

            cell.id =
                `cell-${row}-${col}`;


            rowElement.appendChild(cell);
        }


        board.appendChild(rowElement);
    }
}


// ==========================================
// SUBMIT GUESS
// ==========================================

document
    .getElementById("guessForm")
    .addEventListener("submit", async function (event) {

        event.preventDefault();


        if (!currentGameId) {

            return;
        }


        const input =
            document.getElementById("guessInput");


        const guess =
            input.value
                .trim()
                .toUpperCase();


        // ------------------------------
        // Validate 5 letters
        // ------------------------------

        if (!/^[A-Z]{5}$/.test(guess)) {

            showMessage(
                "gameMessage",
                "Enter exactly 5 English letters.",
                false
            );

            return;
        }


        try {

            const response =
                await fetch(
                    `/game/${currentGameId}/guess`,
                    {

                        method: "POST",

                        headers: {
                            "Content-Type":
                                "application/json"
                        },

                        body: JSON.stringify({

                            username:
                            currentUsername,

                            guess:
                            guess
                        })
                    }
                );


            const data =
                await response.json();


            if (!response.ok) {

                showMessage(
                    "gameMessage",
                    data.message ||
                    "Unable to submit guess",
                    false
                );

                return;
            }


            // Display current guess

            displayGuess(
                data.guess,
                data.result
            );


            currentAttempt =
                data.attemptsUsed;


            document
                .getElementById("attempts")
                .innerText =
                currentAttempt;


            input.value = "";


            // ------------------------------
            // GAME OVER
            // ------------------------------

            if (data.gameOver) {

                currentGameId = "";


                input.disabled = true;

                document
                    .getElementById("guessButton")
                    .disabled = true;


                if (data.won) {

                    showResult(
                        "🎉 Congratulations!",
                        "You guessed the word correctly!"
                    );

                } else {

                    showResult(
                        "Better Luck Next Time!",
                        "You used all 5 guesses."
                    );
                }


                return;
            }


            showMessage(
                "gameMessage",
                "Try again!",
                true
            );


            input.focus();


        } catch (error) {

            console.error(error);

            showMessage(
                "gameMessage",
                "Unable to connect to server",
                false
            );
        }

    });


// ==========================================
// DISPLAY GUESS
// ==========================================

function displayGuess(
    guess,
    result
) {

    const row =
        currentAttempt;


    for (let i = 0; i < 5; i++) {

        const cell =
            document.getElementById(
                `cell-${row}-${i}`
            );


        cell.innerText =
            guess[i];


        if (result[i] === "GREEN") {

            cell.classList.add("green");

        } else if (
            result[i] === "ORANGE"
        ) {

            cell.classList.add("orange");

        } else {

            cell.classList.add("grey");
        }
    }
}


// ==========================================
// RESULT MODAL
// ==========================================

function showResult(
    title,
    message
) {

    document
        .getElementById("resultTitle")
        .innerText = title;


    document
        .getElementById("resultMessage")
        .innerText = message;


    document
        .getElementById("resultModal")
        .classList.remove("hidden");
}


function closeResult() {

    document
        .getElementById("resultModal")
        .classList.add("hidden");


    goHome();
}


// ==========================================
// GO HOME
// ==========================================

function goHome() {

    currentGameId = "";

    currentAttempt = 0;


    document
        .getElementById("guessInput")
        .disabled = true;


    document
        .getElementById("guessButton")
        .disabled = true;


    document
        .getElementById("board")
        .innerHTML = "";


    document
        .getElementById("attempts")
        .innerText = "0";


    hideAllScreens();


    document
        .getElementById("homeScreen")
        .classList.remove("hidden");
}


// ==========================================
// LOGOUT
// ==========================================

function logout() {

    currentUsername = "";

    currentRole = "";

    currentGameId = "";

    currentAttempt = 0;


    document
        .getElementById("loginForm")
        .reset();


    hideAllScreens();


    document
        .getElementById("loginScreen")
        .classList.remove("hidden");
}


// ==========================================
// MESSAGE HELPER
// ==========================================

function showMessage(
    elementId,
    message,
    success
) {

    const element =
        document.getElementById(elementId);


    element.innerText =
        message;


    element.classList.remove(
        "success-message"
    );


    if (success) {

        element.classList.add(
            "success-message"
        );
    }
}

// ==========================================
// ADMIN - DAILY REPORT
// ==========================================

async function getDailyReport() {

    const date =
        document
            .getElementById("reportDate")
            .value;


    if (!date) {

        alert("Please select a date.");

        return;
    }


    try {

        const response =
            await fetch(
                `/admin/report/daily?date=${date}`
            );


        const data =
            await response.json();


        if (!response.ok) {

            alert(
                data.message ||
                "Unable to load report"
            );

            return;
        }


        const report =
            document.getElementById("dailyReport");


        report.innerHTML = `

            <h3>
                Daily Report - ${data.date}
            </h3>

            <div class="report-stats">

                <div class="stat-box">

                    Users Played

                    <span class="stat-number">
                        ${data.numberOfUsers}
                    </span>

                </div>


                <div class="stat-box">

                    Correct Guesses

                    <span class="stat-number">
                        ${data.correctGuesses}
                    </span>

                </div>

            </div>

        `;


        report.classList.remove("hidden");


    } catch (error) {

        console.error(error);

        alert(
            "Unable to connect to server"
        );
    }
}

// ==========================================
// ADMIN - USER REPORT
// ==========================================

async function getUserReport() {

    const username =
        document
            .getElementById("reportUsername")
            .value
            .trim();


    if (!username) {

        alert("Please enter a username.");

        return;
    }


    try {

        const response =
            await fetch(
                `/admin/report/user/${encodeURIComponent(username)}`
            );


        const data =
            await response.json();


        if (!response.ok) {

            alert(
                data.message ||
                "Unable to load user report"
            );

            return;
        }


        const report =
            document
                .getElementById("userReport");


        // --------------------------------
        // Build table
        // --------------------------------

        let rows = "";


        if (
            !data ||
            data.length === 0
        ) {

            rows = `

                <tr>

                    <td colspan="3">
                        No games found.
                    </td>

                </tr>

            `;

        } else {

            data.forEach(item => {

                rows += `

                    <tr>

                        <td>
                            ${item.date}
                        </td>

                        <td>
                            ${item.wordsTried}
                        </td>

                        <td>
                            ${item.correctGuesses}
                        </td>

                    </tr>

                `;

            });

        }


        report.innerHTML = `

            <h3>
                User Report - ${username}
            </h3>

            <table class="report-table">

                <thead>

                    <tr>

                        <th>Date</th>

                        <th>Words Tried</th>

                        <th>Correct Guesses</th>

                    </tr>

                </thead>

                <tbody>

                    ${rows}

                </tbody>

            </table>

        `;


        report.classList.remove("hidden");


    } catch (error) {

        console.error(error);

        alert(
            "Unable to connect to server"
        );
    }
}