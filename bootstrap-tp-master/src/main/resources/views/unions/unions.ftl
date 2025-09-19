<#ftl encoding="utf-8">

<body xmlns="http://www.w3.org/1999/html">

<ul>
    <#list buildings as building>
        <li>${building.id} - ${building.name} ${building.adress}</li>
    </#list>
</ul>

</body>

</html>
