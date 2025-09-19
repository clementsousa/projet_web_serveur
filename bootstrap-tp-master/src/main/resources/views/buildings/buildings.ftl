<#ftl encoding="utf-8">
<head>
    <title>Liste des immeubles</title>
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
    <div class="afficheListe mt-3">
        <ul>
            <#list buildings as building>
                <li class="ml-3">
                    <a href="./buildings/${building.idBuilding}">Immeuble ${building.name}</a> -  ${building.address}
                    <form action="/buildings/${building.idBuilding}/update/building" method="post">
                        <div class="button">
                            <button type="button" class="btn btn-secondary" data-toggle="modal" data-target="#editBuilding${building.idBuilding}">
                                Modifier l'immeuble
                            </button>
                        </div>
                    </form>
                    <form action="/buildings/delete/${building.idBuilding}" method="post">
                        <div class="button">
                            <button class="btn btn-danger" type="submit">Supprimer cet immeuble</button>
                        </div>
                    </form>
                </li>
            </#list>
        </ul>
    </div>

       
    <div class="button">
        <button type="button" class="btn btn-success" data-toggle="modal" data-target="#addBuilding">
            Ajouter un immeuble
        </button>
    </div>

    <div class="modal fade" id="addBuilding" tabindex="-1" role="dialog" aria-labelledby="exampleModalLabel" aria-hidden="true">
        <div class="modal-dialog" role="document">
            <div class="modal-content">
                <div class="modal-header">
                    <h5 class="modal-title" id="exampleModalLabel">Ajouter un immeuble</h5>
                    <button type="button" class="close" data-dismiss="modal" aria-label="Close">
                    <span aria-hidden="true">&times;</span>
                    </button>
                </div>
            <form action="/buildings" method="post">
                <div class="modal-body">
                    <ul>
                        <li>
                            <label for="name">Nom </label>
                            <input type="text" id="name" name="name" required/>
                        </li>
                        <li>
                            <label for="address">Adresse</label>
                            <input type="text" id="address" name="address" required/>
                        </li>
                    </ul>
                </div>
                <div class="modal-footer">
                    <button type="button" class="btn btn-secondary" data-dismiss="modal">Fermer</button>
                    <button class="btn btn-success" type="submit">Ajouter un immeuble</button>
                </div>
                </form>
            </div>
        </div>
    </div>


     <#list buildings as building>
        <div class="modal fade" id="editBuilding${building.idBuilding}" tabindex="-1" role="dialog" aria-labelledby="exampleModalLabel" aria-hidden="true">
            <div class="modal-dialog" role="document">
                <div class="modal-content">
                    <div class="modal-header">
                        <h5 class="modal-title" id="exampleModalLabel">Modifier l'immeuble</h5>
                        <button type="button" class="close" data-dismiss="modal" aria-label="Close">
                        <span aria-hidden="true">&times;</span>
                        </button>
                    </div>
                    <form action="/buildings/${building.idBuilding}/update/building" method="post">
                        <div class="modal-body">
                            <ul>
                                <li>
                                    <label for="name">Nom </label>
                                    <input type="text" id="name" name="name" value="${building.name}" required/>
                                </li>
                                <li>
                                    <label for="address">Adresse</label>
                                    <input type="text" id="address" name="address" value="${building.address}" required/>
                                </li>
                            </ul>
                        </div>
                        <div class="modal-footer">
                            <button type="button" class="btn btn-secondary" data-dismiss="modal">Fermer</button>
                            <button class="btn btn-success" type="submit">Modifier l'immeuble</button>
                        </div>
                    </form>
                </div>
            </div>
        </div>
    </#list>
</body>

</html>
