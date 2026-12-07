<%@ page contentType="text/html;charset=UTF-8" language="java" %>
    <% String path=request.getContextPath(); %>

        <!DOCTYPE html>
        <html>

        <head>
            <title>Student Management</title>

            <style>
                body {
                    font-family: Arial;
                    margin: 30px;
                }

                table {
                    border-collapse: collapse;
                    width: 60%;
                }

                th,
                td {
                    border: 1px solid #ddd;
                    padding: 10px;
                    text-align: left;
                }

                th {
                    background-color: #eee;
                }

                button {
                    padding: 8px 15px;
                    cursor: pointer;
                }
            </style>
        </head>

        <body>

            <h2>Student Management System</h2>

            <button onclick="loadStudents()">Load Employees</button>

            <br><br>

            <input type="number" id="empId" placeholder="Search by ID...">
            <button onclick="findById()">Search</button>

            <table>
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Name</th>
                        <th>Gender</th>
                    </tr>
                </thead>

                <tbody id="studentTable">
                </tbody>
            </table>


            <script>

                async function loadStudents() {

                    try {

                        // Call REST API
                        const response = await fetch("<%= path %>/api/employees");

                        if (!response.ok) {
                            throw new Error("HTTP " + response.status + " from " + response.url);
                        }

                        // Convert JSON response into JavaScript objects
                        const employees = await response.json();

                        const table = document.getElementById("studentTable");
                        table.innerHTML = "";

                        // Display students  (\${ } is escaped so JSP does not touch it)
                        // employees.forEach(employee => {

                        //     const row = `
                        //         <tr>
                        //             <td>\${employee.id}</td>
                        //             <td>\${employee.name}</td>
                        //             <td>\${employee.gender}</td>
                        //         </tr>
                        //     `;

                        //     table.innerHTML += row;
                        // });

                        for (let i = 0; i < employees.length; i++) {

                            const employee = employees[i];
                            const row = `
                        <tr>
                            <td>\${employee.id}</td>
                            <td>\${employee.name}</td>
                            <td>\${employee.gender}</td>
                        </tr>
                    `;
                            table.innerHTML += row; // Append the row to the table
                        }

                    } catch (error) {
                        console.error("Error loading students:", error);
                    }

                }

                async function findById() {
                    const id = document.getElementById("empId").value; //get from user input
                    const table = document.getElementById("studentTable");

                    table.innerHTML = "";

                    try {
                        const response = await fetch("<%= path %>/api/employees/" + id);

                        if (!response.ok) {
                            throw new Error("HTTP" + response.status);
                        }

                        const employee = await response.json();

                        const row = `
                         <tr>
                             <td>\${employee.id}</td>
                             <td>\${employee.name}</td>
                             <td>\${employee.gender}</td>
                         </tr>
                     `;
                        table.innerHTML += row; // Append the row to the table
                    }
                    catch (error) {
                        console.error("Error finding employee:", error);
                    }
                }

            </script>

        </body>

        </html>