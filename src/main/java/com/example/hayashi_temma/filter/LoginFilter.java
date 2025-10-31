package com.example.hayashi_temma.filter;

import com.example.hayashi_temma.repository.entity.User;
import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

public class LoginFilter implements Filter {

    @Override
    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest request = (HttpServletRequest) req;
        HttpServletResponse response = (HttpServletResponse) res;

        // ①既存セッションを取得（なければ null）
        HttpSession session = request.getSession(false);

        // ②セッションがない or ログイン情報がない場合
        if (session == null || session.getAttribute("loginUser") == null) {

            // セッションが無い場合は新しく作成（メッセージ格納のため）
            HttpSession newSession = request.getSession(true);
            newSession.setAttribute("errorMessages", "ログインしてください");

            ///login にリダイレクト（コンテキストパス付き）
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        // ③ログイン済みなら次の処理へ
        chain.doFilter(req, res);
    }
}
