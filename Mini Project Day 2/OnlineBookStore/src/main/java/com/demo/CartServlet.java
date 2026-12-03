package com.demo;

import java.io.IOException;
import java.util.ArrayList;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/cart")
public class CartServlet extends HttpServlet {

    // Get the cart from the session, or create it if it doesn't exist.
    @SuppressWarnings("unchecked")
    private ArrayList<String> getCart(HttpSession session) {
        ArrayList<String> cart =
                (ArrayList<String>) session.getAttribute("cart");

        if (cart == null) {
            cart = new ArrayList<>();
            session.setAttribute("cart", cart);
        }

        return cart;
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        ArrayList<String> cart = getCart(session);

        String action = request.getParameter("action");

        if ("remove".equals(action)) {
            String indexValue = request.getParameter("index");

            try {
                int index = Integer.parseInt(indexValue);

                if (index >= 0 && index < cart.size()) {
                    cart.remove(index);
                }
            } catch (NumberFormatException e) {
                // Ignore an invalid item index.
            }

        } else {
            String book = request.getParameter("book");
            String price = request.getParameter("price");

            if (book != null && price != null) {
                cart.add(book + " - ₹" + price);
            }
        }

        session.setAttribute("cart", cart);
        response.sendRedirect("cart");
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        ArrayList<String> cart = getCart(session);

        response.setContentType("text/html;charset=UTF-8");

        var out = response.getWriter();

        out.println("<html><head><title>Shopping Cart</title></head><body>");
        out.println("<h2>Your Shopping Cart</h2>");

        if (cart.isEmpty()) {
            out.println("<p>Your cart is empty.</p>");
        } else {
            out.println("<ul>");

            for (int i = 0; i < cart.size(); i++) {
                out.println("<li>");
                out.println(cart.get(i));

                out.println("<form action='cart' method='post'>");
                out.println("<input type='hidden' name='action' value='remove'>");
                out.println("<input type='hidden' name='index' value='" + i + "'>");
                out.println("<input type='submit' value='Remove'>");
                out.println("</form>");

                out.println("</li>");
            }

            out.println("</ul>");
        }

        out.println("<a href='catalogue.html'>Continue Shopping</a>");
        out.println("<br><a href='checkout'>Proceed to Checkout</a>");
        out.println("<br><a href='logout'>Logout</a>");

        out.println("</body></html>");
    }
}