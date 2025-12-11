<%@ page import="java.util.*, dao.ClientDAO, model.Client" %>

<!DOCTYPE html>
<html>
<head>
    <link rel="stylesheet" href="style.css">
    <title>Painel</title>
</head>

<body>

<div class="container">

    <h1>Controle de Vale Mensal</h1>

    <!-- Adicionar cliente -->
    <div class="add-block">
        <form action="client" method="POST">
            <input type="hidden" name="action" value="add">
            <input type="text" name="name" placeholder="Nome do cliente" required>
            <button type="submit">Adicionar</button>
        </form>
    </div>

    <!-- Tabela -->
    <table>
        <tr>
            <th>Cliente</th>
            <th>Usou vale?</th>
            <th>Vale</th>
            <th>Excluir</th>
        </tr>

        <%
            for (Client c : ClientDAO.getAll()) {
                boolean used = c.usedValeThisMonth();
        %>

        <tr>
            <td><%= c.getName() %></td>
            <td><%= used ? "Sim" : "Não" %></td>

            <td>
                <form action="client" method="POST">
                    <input type="hidden" name="action" value="vale">
                    <input type="hidden" name="id" value="<%= c.getId() %>">
                    <button <%= used ? "disabled" : "" %>>
                        <%= used ? "Usado" : "Usar vale" %>
                    </button>
                </form>
            </td>

            <td>
                <form action="client" method="POST"
                      onsubmit="return confirm('Excluir cliente?');">
                    <input type="hidden" name="action" value="delete">
                    <input type="hidden" name="id" value="<%= c.getId() %>">
                    <button class="delete">Excluir</button>
                </form>
            </td>
        </tr>

        <% } %>

    </table>
</div>

</body>
</html>