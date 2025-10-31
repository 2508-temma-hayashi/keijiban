package com.example.hayashi_temma.filter;

import com.example.hayashi_temma.repository.entity.User;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Component;

import java.io.IOException;



//Springが読み取って、クラスからDIしてオブジェクトを作成して、Beanの箱に入れる
public class AdministratorFilter implements Filter {


    @Override
    //「Filter を使うときは、doFilter(ServletRequest, ServletResponse, FilterChain) って名前・引数で書いてね」ってルールがある。
    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain)
            throws IOException, ServletException {

        //Spring Boot や Tomcat が動かしてるのは HTTP通信。
        //getSession() や sendRedirect() は「HttpServletRequest」や「HttpServletResponse」専用のメソッド
        //それらを使うためにこれをキャストしておく
        HttpServletRequest request = (HttpServletRequest) req;
        HttpServletResponse response = (HttpServletResponse) res;


        HttpSession session = request.getSession(false);
        // セッション自体が無ければログイン画面へ
        if (session == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        // セッションからユーザー情報を取得
        User loginUser = (User) session.getAttribute("loginUser");

        // ユーザー情報が無ければログイン画面へ
        if (loginUser == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        // 総務人事部でなければ拒否
        if (loginUser.getDepartmentId() != 1) {
            session.setAttribute("errorMessages", "無効なアクセスです");
            response.sendRedirect(request.getContextPath() + "/home");
            return;
        }

        // ここまで来たらOK → 次の処理へ
        chain.doFilter(request, response);
    }
}