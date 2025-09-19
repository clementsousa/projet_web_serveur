<#ftl encoding="utf-8">
<html xmlns="http://www.w3.org/1999/xhtml">

<head>
    <title>Liste des occupants</title>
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
    <div class="afficheListe mt-3">
        <#list people as p>
            <li class="ml-3">
                <b>${p.firstName} ${p.lastName} </b>joignable au <b>${p.phoneNum}</b>
                <#list flats as flat>
                    <#if flat.idFlat==p.idFlat>
                        <div>
                            <a href="/flats/${flat.idFlat}">Appartement numéro ${flat.floor} situé à l'étage ${flat.num}</a>, avec une superficie de ${flat.area}m²
                        </div>
                        <#list buildings as building>
                        <#if flat.idBuilding==building.idBuilding>
                            <ul>
                                <li class="border border-secondary rounded"><a href="/buildings/${building.idBuilding}"> Immeuble ${building.name} </a></li>
                                <li class="border border-secondary rounded">Adresse : ${building.address}</li>
                            </ul>
                            <#break>
                        </#if>
                    </#list>
                    </#if>
                    
                </#list>
                <form action="people/update/${p.idPeople}" method="post">
                    <div class="button">
                        <button type="button" class="btn btn-secondary" data-toggle="modal" data-target="#editPeople${p.idPeople}">
                            Modifier la personne
                        </button>
                    </div>
                </form>
                <form action="people/delete/${p.idPeople}" method="post">
                    <div class="button">
                        <button class="btn btn-danger" type="submit">Supprimer la personne</button>
                    </div>
                </form> 
                
            </li>
        </#list>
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
                    <form action="people/update/${p.idPeople}" method="post">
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
                                    <input type="radio" id="Propriétaire" name="isRenter" value="false" <#if !p.isRenter> checked </#if> >    
                                    <label for="Propriétaire">Propriétaire </label>
                                </div>
                                <div>
                                    <input type="radio" id="Locataire" name="isRenter" value="true"  <#if p.isRenter> checked </#if>>    
                                    <label for="Locataire">Locataire </label>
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
