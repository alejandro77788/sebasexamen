package com.app;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.IOException;
import java.sql.*;
import java.util.*;

@WebServlet("/ComentarioServlet")
public class ComentarioServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String usuario = request.getParameter("usuario");
        String resenia = request.getParameter("resenia");

        if (usuario != null && resenia != null &&
            !usuario.trim().isEmpty() && !resenia.trim().isEmpty()) {

            try (Connection conn = ConexionDB.getConnection()) {

                String sql = "INSERT INTO resenias (usuario, resenia) VALUES (?, ?)";
                PreparedStatement ps = conn.prepareStatement(sql);
                ps.setString(1, usuario);
                ps.setString(2, resenia);
                ps.executeUpdate();

            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        response.sendRedirect(request.getContextPath() + "/ComentarioServlet");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<String> usuarios = new ArrayList<>();
        List<String> resenias = new ArrayList<>();

        try (Connection conn = ConexionDB.getConnection()) {

            String sql = "SELECT usuario, resenia FROM resenias";
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                usuarios.add(rs.getString("usuario"));
                resenias.add(rs.getString("resenia"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        request.setAttribute("usuarios", usuarios);
        request.setAttribute("resenias", resenias);

        RequestDispatcher rd = request.getRequestDispatcher("vistas/comentarios.jsp");
        rd.forward(request, response);
    }
}