# SAE 3.01 - Cartes du Trello

## Iteration 1 - Analyse du code Java

### Creer le modele Java d’un diagramme UML
Creer les objets qui representent les classes, les interfaces et leurs membres. Prevoir aussi un objet pour representer un lien entre deux types.

### Charger les types d’un package Java compile
a partir du dossier des classes compilees et du nom du package, retrouver les fichiers .class du package. Charger les types pour pouvoir les inspecter.

### Separer les classes et les interfaces du package
Parmi les types charges, recuperer les classes dans une liste et les interfaces dans une autre. Tester le resultat sur un package qui contient les deux.

### Lire les membres declares dans chaque type Java
Utiliser l’introspection pour recuperer ses attributs, ses methodes et ses constructeurs. Par exemple, retrouver l’attribut race et la methode aboyer dans Chien.

### Detecter les heritages, les implementations et les associations
Reperer les liens entre les types analyses. Par exemple, Chien herite d’Animal et implemente Mangeur, tandis que Proprietaire est associe a Chien par un attribut.

## Iteration 2 - Generation du diagramme et source PlantUML

### Construire le modele UML a partir du package analyse
Creer les representations completes des types en utilisant l’analyse de l’iteration 2. Le contrôleur stocke les types et les liens dans les deux gestionnaires.

### Exporter le code source du diagramme en PlantUML (.puml)
Transformer les classes et leurs relations en texte PlantUML. Enregistrer ce texte dans un fichier .puml que l’on peut ouvrir et modifier.

## Iteration 3 - Affichage JavaFX, aperçu PlantUML et export image

### Afficher les classes et leurs relations dans JavaFX
Dessiner une boîte par classe ou interface, avec ses attributs et ses operations. Tracer les liens UML entre les boîtes a partir du modele genere.

### Previsualiser le rendu PlantUML dans l’application
Afficher un aperçu du diagramme produit par PlantUML dans l’interface. L’utilisateur peut voir le rendu avant de l’enregistrer.

### Enregistrer le diagramme sous forme d’image
Permettre a l’utilisateur de choisir un emplacement pour le fichier image. Il peut ensuite ouvrir l’image ou l’inserer dans un document.

## Iteration 4 - Creer des classes et des liens, exporter le rendu

### Exporter le resultat d’une compilation PlantUML
Faire compiler le code source par PlantUML. Enregistrer le rendu produit par cette compilation dans le format prevu pour cet export.

### Creer une classe dans le diagramme
Saisir le nom de la nouvelle classe et l’ajouter au modele. Une nouvelle boîte apparaît dans le diagramme.

### Creer un lien UML entre deux classes
Choisir une source, une cible et le type de lien. Ajouter la relation au modele et afficher le lien entre les deux boîtes.

## Iteration 5 - Modifier les classes et generer les fichiers Java

### Generer les squelettes .java des classes creees
a partir d’une classe creee dans l’application, produire un fichier .java avec sa declaration, ses attributs et ses signatures. L’utilisateur peut ensuite completer les corps des methodes.

### Supprimer une classe et ses liens UML
Retirer la classe selectionnee du modele. Enlever aussi les relations qui la concernent et mettre a jour l’affichage.

### Ajouter ou retirer une methode d’une classe
Selectionner une classe puis ajouter une methode avec sa signature, ou en retirer une. Mettre a jour la partie des operations de la boîte.

### Ajouter ou retirer un attribut d’une classe
Selectionner une classe puis ajouter un attribut avec un nom, un type et une visibilite, ou en retirer un. Mettre a jour la liste des attributs de la boîte.

### Modifier le nom ou la visibilite d’une classe
Selectionner une classe et modifier ses informations, par exemple son nom ou sa visibilite. Reporter la modification dans le modele et dans la boîte.

## Iteration 6 - Organiser l’affichage

### Deplacer une classe a la souris
Permettre de deplacer une boîte par glisser-deposer. Les liens restent attaches a la boîte pendant le deplacement.

### Masquer ou reafficher une classe dans le diagramme
Retirer temporairement une boîte et ses liens de la vue. La classe reste dans le modele et peut être reaffichee.

### Choisir les methodes visibles dans une classe
Permettre de choisir les methodes visibles dans la boîte. Les methodes masquees restent dans le modele.

### Masquer ou reafficher le parent d’une classe
Pour une classe selectionnee, permettre de masquer ou de reafficher son parent dans la vue. Le lien d’heritage suit l’etat de l’affichage.

### Masquer ou reafficher les interfaces implementees
Pour une classe selectionnee, permettre de masquer ou de reafficher les interfaces qu’elle implemente. Les liens d’implementation suivent l’etat de l’affichage.
