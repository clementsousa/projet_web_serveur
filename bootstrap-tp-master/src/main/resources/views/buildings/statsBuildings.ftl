<#ftl encoding="utf-8">

<head>
    <title>Statistiques</title>
    <link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/css/bootstrap.min.css">    
    <link href="../styleFlat.css" rel="stylesheet">
    <script src="https://code.jquery.com/jquery-3.5.1.slim.min.js" defer></script>
    <script src="https://cdn.jsdelivr.net/npm/@popperjs/core@2.5.4/dist/umd/popper.min.js" defer></script>
    <script src="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/js/bootstrap.min.js" defer></script>
</head>

<body xmlns="http://www.w3.org/1999/html">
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
                <form action="/disconnect" method="post" class="form-inline my-2 my-lg-0">
                    <button class="btn btn-outline-danger" type="submit">Se déconnecter</button>
                </form>
            </div>
        </div>
    </nav>
    <div class="container mt-5">
        <h2>Le parc immobilier est loué à ${percentageAll*100} %</h2>
        <ul class="list-group">
            <#list emptyAll as key, value>
            <li class="list-group-item mt-3">Il y a <#if value[1]!=0>${100*value[0]/value[1]}%<#else>0%</#if>
                (${value[0]} appartements loués sur un total de ${value[1]} appartements) dans <a
                    href="/buildings/${key}">l'Immeuble
                    <#list buildings as building>
                        <#if building.idBuilding?string == key>
                            ${building.name}</a> à ${building.address}</li>
                        </#if>
                    </#list>
            </#list>
        </ul>
        <h3 class="mt-2">${percentageRenter*100}% des personnes sont locataires.</h3>
    </div>

</body>

</html>
