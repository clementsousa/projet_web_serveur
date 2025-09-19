<#ftl encoding="utf-8">
<html xmlns="http://www.w3.org/1999/xhtml">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Page d'accueil</title>
  <link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/css/bootstrap.min.css">    
  <link href="./style.css" rel="stylesheet">
  <script src="https://code.jquery.com/jquery-3.5.1.slim.min.js" defer></script>
  <script src="https://cdn.jsdelivr.net/npm/@popperjs/core@2.5.4/dist/umd/popper.min.js" defer></script>
  <script src="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/js/bootstrap.min.js" defer></script> 
  <link rel="icon" href="/favicon.ico">
</head>
<body>
    <nav class="navbar navbar-expand-lg navbar-dark bg-dark">
        <div class="container">
            <a class="navbar-brand" href="/">Emobilier</a>
            <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarSupportedContent" aria-controls="navbarSupportedContent" aria-expanded="false" aria-label="Toggle navigation">
                <span class="navbar-toggler-icon"></span>
            </button>
            <div class="collapse navbar-collapse justify-content-between" id="navbarSupportedContent">
                <ul class="navbar-nav">
                    <li class="nav-item">
                        <a class="nav-link active" aria-current="page" href="/">Accueil</a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link" href="/buildings">Immeubles</a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link" href="/people">Personnes</a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link" href="/statistics">Statistiques</a>
                    </li>
                </ul>
            </div>
        </div>
    </nav>
    <div class="jumbotron">
    <h1 class="display-4">Bienvenue sur Emobilier</h1>
    <#if !isConnected>
        <a class="btn btn-primary btn-lg" href="/login" role="button">Se connecter</a>
        <a class="btn btn-secondary btn-lg" href="/signup" role="button">S'inscrire</a>
    <#else>
        <form action="/disconnect" method="post">
            <button class="btn btn-danger" type="submit">Se déconnecter</button>
        </form>
    </#if>
    </div>

    <div class="container mt-3">
        <div class="row">
            <div class="col-md-4">
                <div class="card text-center">
                    <img src="./pics/building.svg" class="card-img-top mt-3" height="100px" width="100px" >
                    <h3>Immeubles</h3>
                    <p>Gérer vos immeubles</p>
                    <a class="stretched-link" href="/buildings"></a>
                </div>
            </div>
            <div class="col-md-4">
                <div class="card text-center">
                    <img src="./pics/people.svg" class="card-img-top mt-3" height="100px" width="100px" >
                    <h3>Personnes</h3>
                    <p>Voir la liste des personnes</p>
                    <a class="stretched-link" href="/people"></a>
                </div>
            </div>
            <div class="col-md-4">
                <div class="card text-center">
                    <img src="./pics/statistics.svg" class="card-img-top mt-3" height="100px" width="100px" >
                    <h3>Statistiques</h3>
                    <p>Voir les statistiques de vos immeubles</p>
                    <a class="stretched-link" href="/statistics"></a>
                </div>
            </div>
        </div>
    </div>
    
</body>
</html>
