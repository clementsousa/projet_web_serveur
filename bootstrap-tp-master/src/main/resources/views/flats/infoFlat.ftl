<#ftl encoding="utf-8">
<html xmlns="http://www.w3.org/1999/xhtml">

<head>
    <title>Informations sur l'appartement</title>
    <link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/css/bootstrap.min.css">    
    <link href="../styleFlat.css" rel="stylesheet">
    <script src="https://code.jquery.com/jquery-3.5.1.slim.min.js" defer></script>
    <script src="https://cdn.jsdelivr.net/npm/@popperjs/core@2.5.4/dist/umd/popper.min.js" defer></script>
    <script src="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/js/bootstrap.min.js" defer></script>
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
                <form action="/disconnect" method="post" class="form-inline my-2 my-lg-0">
                    <button class="btn btn-outline-danger" type="submit">Se déconnecter</button>
                </form>
            </div>
        </div>
    </nav>

    <h1> Appartement (de <a href="../buildings/${flat.idBuilding}">l'Immeuble ${flat.idBuilding}</a>) </h1>
    <h2> Appartement numéro ${flat.floor} situé à l'étage ${flat.num}, avec une superficie de ${flat.area}m² </h2>
    <div class="afficheListe">
        <h3>Propriétaire:</h3>
        <ul>
            <#list people as p>
                <#if !p.isRenter>
                    <li>
                        ${p.firstName} ${p.lastName} joignable au ${p.phoneNum}
                        <form action="people/update/${p.idPeople}" method="post">
                            <div class="button">
                                <button type="button" class="btn btn-secondary" data-toggle="modal" data-target="#editPeople${p.idPeople}">
                                    Modifier la personne
                                </button>
                            </div>
                        </form>
                        <form action="/flats/${flat.idFlat}/delete/${p.idPeople}" method="post">
                            <div class="button">
                                <button class="btn btn-danger" type="submit">Supprimer</button>
                            </div>
                        </form>
                    </li>
                </#if>

            </#list>
        </ul>
    </div>


    <div class="afficheListe">
        <h3>Locataire:</h3>
        <ul>
            <#list people as p>
                <#if p.isRenter>
                    <li>
                        ${p.firstName} ${p.lastName} joignable au ${p.phoneNum}
                        <form action="/flats/${flat.idFlat}/people/update/${p.idPeople}" method="post">
                            <div class="button">
                                <button type="button" class="btn btn-secondary" data-toggle="modal" data-target="#editPeople${p.idPeople}">
                                    Modifier la personne
                                </button>
                            </div>
                        </form>
                        <form action="/flats/${flat.idFlat}/delete/${p.idPeople}" method="post">
                            <div class="button">
                                <button class ="btn btn-danger" type="submit">Supprimer</button>
                            </div>
                        </form> 
                    </li>
                </#if>
            </#list>
        </ul>
    </div>

    <div class="button">
        <button type="button" class="btn btn-success" data-toggle="modal" data-target="#addUsager">
            Ajouter un usager
        </button>
    </div>
    <div class="modal fade" id="addUsager" tabindex="-1" role="dialog" aria-labelledby="exampleModalLabel" aria-hidden="true">
        <div class="modal-dialog" role="document">
            <div class="modal-content">
                <div class="modal-header">
                    <h5 class="modal-title" id="exampleModalLabel">Ajouter un usager</h5>
                    <button type="button" class="close" data-dismiss="modal" aria-label="Close">
                    <span aria-hidden="true">&times;</span>
                    </button>
                </div>
            <form action="/flats/${flat.idFlat}" method="post">
                <div class="modal-body">
                        <ul>
                            <li>
                                <label for="lastName">Nom: </label>
                                <input type="text" id="lastName" name="lastName" required/>
                            </li>
                            <li>
                                <label for="firstName">Prénom: </label>
                                <input type="text" id="firstName" name="firstName" required />
                            </li>
                            <li>
                                <label for="phoneNum">Numéro de téléphone: </label>
                                <input type="text" id="phoneNum" name="phoneNum" required />
                            </li>
                        </ul>
                    <fieldset>
                        <div>
                            <input type="radio" id="Propriétaire" name="isRenter" value="false" checked >    
                            <label for="Propriétaire">Propriétaire </label>
                        </div>
                        <div>
                            <input type="radio" id="Locataire" name="isRenter" value="true"  >    
                            <label for="Locataire">Locataire </label>
                        </div>
                    </fieldset>
                </div>
                <div class="modal-footer">
                    <button type="button" class="btn btn-secondary" data-dismiss="modal">Fermer</button>
                    <button class="btn btn-success" type="submit">Ajouter un usager</button>
                </div>
                </form>
            </div>
        </div>
    </div>

    <#list people as p>
        <div class="modal fade" id="editPeople${p.idPeople}" tabindex="-1" role="dialog" aria-labelledby="exampleModalLabel" aria-hidden="true">
            <div class="modal-dialog" role="document">
                <div class="modal-content">
                    <div class="modal-header">
                        <h5 class="modal-title" id="exampleModalLabel">Modifier la personne</h5>
                        <button type="button" class="close" data-dismiss="modal" aria-label="Close">
                        <span aria-hidden="true">&times;</span>
                        </button>
                    </div>
                    <form action="/flats/${flat.idFlat}/people/update/${p.idPeople}" method="post">
                        <div class="modal-body">
                            <ul>
                                <li>
                                    <label for="lastName">Nom</label>
                                    <input type="text" id="lastName" name="lastName" value="${p.lastName}" required/>
                                </li>
                                <li>
                                    <label for="firstName">Prénom</label>
                                    <input type="text" id="firstName" name="firstName" value="${p.firstName}" required />
                                </li>
                                <li>
                                    <label for="phoneNum">Numéro de téléphone</label>
                                    <input type="text" id="phoneNum" name="phoneNum" value="${p.phoneNum}" required />
                                </li>
                            </ul>
                            <fieldset>
                                <div>
                                    <input type="radio" id="PropriétaireEdit${p.idPeople}" name="isRenter" value="false" <#if !p.isRenter> checked </#if> >    
                                    <label for="PropriétaireEdit${p.idPeople}">Propriétaire </label>
                                </div>
                                <div>
                                    <input type="radio" id="LocataireEdit${p.idPeople}" name="isRenter" value="true"  <#if p.isRenter> checked </#if>>    
                                    <label for="LocataireEdit${p.idPeople}">Locataire </label>
                                </div>
                            </fieldset>
                        </div>
                        <div class="modal-footer">
                            <button type="button" class="btn btn-secondary" data-dismiss="modal">Fermer</button>
                            <button class="btn btn-success" type="submit">Modifier la personne</button>
                        </div>
                    </form>
                </div>
            </div>
        </div>
    </#list>
</body>

</html>
