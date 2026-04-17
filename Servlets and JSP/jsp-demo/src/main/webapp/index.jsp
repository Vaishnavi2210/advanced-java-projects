<%@ page import="java.util.Date" %>
<html>
<head>
    <title>Simple JSP Demo</title>
</head>
<body>
<h2>Simple JSP Test</h2>

<%-- Scriptlet --%>
<%-- out.print("This is a scriptlet message."); --%>

<%-- Expression --%>
<p>Expression: <%= "Hello from JSP expression!" %></p>

<%-- Declaration --%>
<%! String message = "Message from declaration"; %>
<p>Declaration: <%= message %></p>


<h2>Simple JSP Demo</h2>

<!-- 1. Scriptlet -->
<%
    String name = "Vaishnavi";
    Date now = new Date();
%>
<p>Scriptlet: Hello, <%= name %>!</p>
<p>Scriptlet: Current Date and Time: <%= now %></p>

<!-- 2. Expression -->
<p>Expression: 5 + 10 = <%= 5 + 10 %></p>

<!-- 3. Declaration -->
<%!
    int counter = 0;
    public int increment() {
        counter++;
        return counter;
    }
%>
<p>Declaration: Counter 1 = <%= increment() %></p>
<p>Declaration: Counter 2 = <%= increment() %></p>



</body>
</html>