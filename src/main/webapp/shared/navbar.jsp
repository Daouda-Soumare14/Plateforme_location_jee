<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<nav class="navbar navbar-expand-lg navbar-dark bg-dark mb-4">
    <div class="container-fluid">
        <li class="nav-item">
            <a class="nav-link text-light" href="produits?action=boutique">Catalogue</a>
        </li>
        <button class="navbar-toggler" type="button" data-bs-toggle="collapse"
                data-bs-target="#navbarSupportedContent" aria-controls="navbarSupportedContent"
                aria-expanded="false" aria-label="Afficher le menu">
            <span class="navbar-toggler-icon"></span>
        </button>

        <div class="collapse navbar-collapse" id="navbarSupportedContent">
            <ul class="navbar-nav me-auto mb-2 mb-lg-0">
                <c:if test="${not empty sessionScope.userConnecter}">
                    <li class="nav-item">
                        <a class="nav-link" href="produits">Produits</a>
                    </li>
                </c:if>
            </ul>

            <ul class="navbar-nav ms-auto mb-2 mb-lg-0">
                <c:if test="${not empty sessionScope.userConnecter}">
                    <li class="nav-item">
                        <span class="navbar-text text-white me-2">
                            ${sessionScope.userConnecter.nom}
                        </span>
                    </li>
                    <li class="nav-item">
                        <a class="btn btn-sm btn-outline-light" href="auth?action=logout">Deconnexion</a>
                    </li>
                </c:if>

                <c:if test="${empty sessionScope.userConnecter}">
                    <li class="nav-item me-2">
                        <a class="btn btn-sm btn-outline-light" href="auth?action=login">Connexion</a>
                    </li>
                    <li class="nav-item">
                        <a class="btn btn-sm btn-light" href="auth?action=register">Inscription</a>
                    </li>
                </c:if>
            </ul>
        </div>
    </div>
</nav>
