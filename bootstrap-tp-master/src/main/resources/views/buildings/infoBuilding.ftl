<#ftl encoding="utf-8">

<head>
    <title>Immeuble ${building.name}</title>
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
    <div class="container mt-4">
        <h1>Immeuble ${building.name}</h1>
        <ul class="list-group">
            <li class="list-group-item">Nom : ${building.name}</li>
            <li class="list-group-item">Adresse : ${building.address}</li>
            <li class="list-group-item">  <#if union?exists>
            <p>
                Le syndicat <b>${union.name}</b> de cet immeuble a comme personne référente <b>${union.nameRef}</b> qui peut être contactée par téléphone au <b>${union.phoneNum}</b> ou par mail à <b>${union.email}</b>.
            </p>
            <div class="button">
                <button type="button" class="btn btn-secondary" data-toggle="modal" data-target="#editUnion">
                    Modifier le syndicat
                </button>
            </div>
    <#else>
        <div class="container mt-4">
            <p>
                L'immeuble ne possède pas de syndicat.
            </p>
            <div class="button">
                <button type="button" class="btn btn-success" data-toggle="modal" data-target="#addUnion">
                    Ajouter le syndicat
                </button>
            </div>
        </div>
    </#if>
        </ul>
    </div>

   


    <#if flats?exists>
        <div class="afficheListe mt-3">
            <#list flats as flat>
                <li class="ml-3">
                    <a href="../flats/${flat.idFlat}">Appartement ${flat.idFlat} </a> situé à l'étage ${flat.floor}, au numéro ${flat.num} et d'une superficie de ${flat.area}m².
                    <form action="/buildings/${building.idBuilding}/update/flat/${flat.idFlat}" method="post">
                        <div class="button">
                            <button type="button" class="btn btn-secondary" data-toggle="modal" data-target="#editFlat${flat.idFlat}">
                                Modifier l'appartement
                            </button>
                        </div>
                    </form>
                    <form action="/buildings/${building.idBuilding}/delete/${flat.idFlat}" method="post">
                        <div class="button">
                            <button type="submit" class="btn btn-danger">Supprimer cet appartement</button>
                        </div>
                    </form>
                </li>
            </#list>
        </div>
    </#if>

    <div class="button">
        <button type="button" class="btn btn-success" data-toggle="modal" data-target="#addFlat">
            Ajouter un appartement
        </button>
    </div>


    <#if union?exists>
        <div class="modal fade" id="editUnion" tabindex="-1" role="dialog" aria-labelledby="exampleModalLabel" aria-hidden="true">
            <div class="modal-dialog" role="document">
                <div class="modal-content">
                    <div class="modal-header">
                        <h5 class="modal-title" id="exampleModalLabel">Modifier le syndicat</h5>
                        <button type="button" class="close" data-dismiss="modal" aria-label="Close">
                        <span aria-hidden="true">&times;</span>
                        </button>
                    </div>
                    <form action="/buildings/${building.idBuilding}/update/union" method="post">
                        <div class="modal-body">
                            <ul>
                                <li>
                                    <label for="name">Nom</label>
                                    <input type="text" id="name" name="name" value="${union.name}" required autofocus/>
                                </li>
                                <li>
                                    <label for="nameRef">Nom du référent</label>
                                    <input type="text" id="nameRef" name="nameRef" value="${union.nameRef}" required/>
                                </li>
                                <li>
                                    <label for="phoneNum">Numéro de téléphone</label>
                                    <input type="text" id="phoneNum" name="phoneNum" value="${union.phoneNum}" required/>
                                </li>
                                <li>
                                    <label for="email">Email</label>
                                    <input type="email" id="email" name="email" value="${union.email}" required/>
                                </li>
                            </ul>
                        </div>
                        <div class="modal-footer">
                            <button type="button" class="btn btn-secondary" data-dismiss="modal">Fermer</button>
                            <button class="btn btn-success" type="submit">Modifier le syndicat</button>
                        </div>
                    </form>
                </div>
            </div>
        </div>
    </#if>


    <div class="modal fade" id="addUnion" tabindex="-1" role="dialog" aria-labelledby="exampleModalLabel" aria-hidden="true">
        <div class="modal-dialog" role="document">
            <div class="modal-content">
                <div class="modal-header">
                    <h5 class="modal-title" id="exampleModalLabel">Ajouter le syndicat</h5>
                    <button type="button" class="close" data-dismiss="modal" aria-label="Close">
                    <span aria-hidden="true">&times;</span>
                    </button>
                </div>
                <form action="/buildings/${building.idBuilding}/union" method="post">
                    <div class="modal-body">
                        <ul>
                            <li>
                                <label for="name">Nom: </label>
                                <input type="text" id="name" name="name" required/>
                            </li>
                            <li>
                                <label for="nameRef">Nom du référent:</label>
                                <input type="text" id="nameRef" name="nameRef" required/>
                            </li>
                            <li>
                                <label for="phoneNum">Numéro de téléphone:</label>
                                <input type="text" id="phoneNum" name="phoneNum" required/>
                            </li>
                            <li>
                                <label for="email">Email</label>
                                <input type="email" id="email" name="email" required/>
                            </li>
                        </ul>
                    </div>
                    <div class="modal-footer">
                        <button type="button" class="btn btn-secondary" data-dismiss="modal">Fermer</button>
                        <button class="btn btn-success" type="submit">Ajouter le syndicat</button>
                    </div>
                </form>
            </div>
        </div>
    </div>


    <div class="modal fade" id="addFlat" tabindex="-1" role="dialog" aria-labelledby="exampleModalLabel" aria-hidden="true">
        <div class="modal-dialog" role="document">
            <div class="modal-content">
                <div class="modal-header">
                    <h5 class="modal-title" id="exampleModalLabel">Ajouter un appartement</h5>
                    <button type="button" class="close" data-dismiss="modal" aria-label="Close">
                    <span aria-hidden="true">&times;</span>
                    </button>
                </div>
                <form action="/buildings/${building.idBuilding}/flat" method="post">
                    <div class="modal-body">
                        <ul>
                            <li>
                                <label for="floor">Etage</label>
                                <input type="number" id="floor" name="floor" required/>
                            </li>
                            <li>
                                <label for="num">Numéro</label>
                                <input type="number" id="num" name="num" required/>
                            </li>
                            <li>
                                <label for="area">Surface (en m²)</label>
                                <input type="number" id="area" name="area" required/>
                            </li>
                        </ul>
                    </div>
                    <div class="modal-footer">
                        <button type="button" class="btn btn-secondary" data-dismiss="modal">Fermer</button>
                        <button class="btn btn-success" type="submit">Ajouter l'appartement</button>
                    </div>
                </form>
            </div>
        </div>
    </div>

    <#if flats?exists>
        <#list flats as flat>
            <div class="modal fade" id="editFlat${flat.idFlat}" tabindex="-1" role="dialog" aria-labelledby="exampleModalLabel" aria-hidden="true">
                <div class="modal-dialog" role="document">
                    <div class="modal-content">
                        <div class="modal-header">
                            <h5 class="modal-title" id="exampleModalLabel">Modifier l'appartement</h5>
                            <button type="button" class="close" data-dismiss="modal" aria-label="Close">
                            <span aria-hidden="true">&times;</span>
                            </button>
                        </div>
                        <form action="/buildings/${building.idBuilding}/update/flat/${flat.idFlat}" method="post">
                            <div class="modal-body">
                                <ul>
                                    <li>
                                        <label for="floor">Etage</label>
                                        <input type="number" id="floor" name="floor" value="${flat.floor}"required/>
                                    </li>
                                    <li>
                                        <label for="num">Numéro</label>
                                        <input type="number" id="num" name="num" value="${flat.num}" required/>
                                    </li>
                                    <li>
                                        <label for="area">Surface (en m²)</label>
                                        <input type="number" id="area" name="area" value="${flat.area}" required/>
                                    </li>
                                </ul>
                            </div>
                            <div class="modal-footer">
                                <button type="button" class="btn btn-secondary" data-dismiss="modal">Fermer</button>
                                <button class="btn btn-success" type="submit">Modifier l'appartement</button>
                            </div>
                        </form>
                    </div>
                </div>
            </div>
        </#list>
    </#if>
</body>

</html>


