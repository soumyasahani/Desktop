<html>
<body>
    <h2>Student List</h2>

    <%
        String[] names = {"Rahul", "Amit", "Riya"};
        int[] ages = {20, 21, 19};
        String[] courses = {
            "Computer Engineering",
            "Information Technology",
            "Computer Engineering"
        };
    %>

    <table border="1">
        <tr>
            <th>Name</th>
            <th>Age</th>
            <th>Course</th>
        </tr>

        <%
            for (int i = 0; i < names.length; i++) {
        %>
            <tr>
                <td><%= names[i] %></td>
                <td><%= ages[i] %></td>
                <td><%= courses[i] %></td>
            </tr>
        <%
            }
        %>
    </table>
</body>
</html>