# Creating an RDF Serialization of GEDCOMX

The primary goal of GEDCOMX (and GEDCOM before it) is to facilitate the sharing of genealogical information. The Semantic Web (and Linked Data) is an increasingly powerful way to connect data scattered over the web, which has great potential given the fractured nature of genealogical databases (i.e., duplicated data hosted in many different places), which is not likely to go away soon. The Semantic Web is based on the [RDF](http://www.w3.org/2011/rdf-wg/wiki/Main_Page) standard for expressing information, so it makes sense to have a way to express genealogical information in RDF. Unfortunately, past attempts to do so, such as [Gedcom-RDF](https://github.com/BruceMWhealton/Gedcom-RDF), [Genont](http://www.zandhuis.nl/sw/genealogy/), [Gen](https://github.com/joshhansen/vocab-gen), and [here](http://jay.askren.net/Projects/SemWeb/), seem to have all been aborted. Perhaps, with the backing of the relatively stable GEDCOMX model (and its use in FamilySearch), a new attempt can be more successful.

This page is intended to post ideas about how to serialize the GEDCOMX data model into RDF, leading to code in this GitHub.

## Components to be developed:
* GEDCOMX (and extensions) expressed as OWL ontologies
* Sample RDF documents converted from real GEDCOMX data (FamilySearch API)
* Documentation of the serialization
* Conversion code
* An example serialization web service using the FamilySearch API

## Developing the Ontology

* Either RDF/XML or RDFa will be the _canonical_ definition.
  * Where will the markup live? Separate GH project? Or here in the wiki (not secure)?
* If RDF/XML is chosen, then there must be an RDFa representation, too, so humans can read it comfortably.
* A JSON-LD _context_ will also be provided so GEDCOM-X JSON files can reference it.
* The ontology will conform to one of the recipes recommended by [Best Practice Recipes for Publishing RDF Vocabularies](http://www.w3.org/TR/swbp-vocab-pub/)
* See [How to Publish Linked Data](http://wifo5-03.informatik.uni-mannheim.de/bizer/pub/LinkedDataTutorial/#recipes) for additional advice.

## Questions to be answered:
* Should the ontology be self-sufficient, with pure GEDCOMX vocabulary?
  * A linked ontology? (equivalencies and subtype relationships to FOAF, BIO, DC, REL, etc.)
  * A minimal ontology? (use FOAF, BIO, DC, REL, etc. as much as possible, and fill in the gaps)
* What are the best/most widely used ontologies to leverage, and do they model person information in the same way as GEDCOMX? [Linked Open Vocabularies](http://lov.okfn.org/dataset/lov/) can help.
* Should it use Named Graphs (Quads), as now allowed in RDF 1.1 and SPARQL, but apparently not in OWL?
* Should it use blank nodes?
* To what level of granularity should the information be broken up, or are there certain datatypes that should just remain packaged/structured text (e.g. Dates)?
* Since Linked Data means accessing information in databases not based on GEDCOMX (presumably on some form of GEDCOM thinking), should the vocabulary be flexible enough to handle other models? For example, GEDCOM family in addition to GEDCOMX pairwise relationships, or various source models.
* Should it follow the structure of the conceptual model precisely, or can it take advantage of shortcuts that could be suggested by the RDF way of doing things?
* Is it possible to create "optional" structures, so that genealogies that don't use the advanced features of GEDCOMX don't have to include the overhead of those features (i.e., it's simple to do something simple)?
* Can we leverage the previous attempts to do genealogy RDF, or toss them because they don't conform to GEDCOMX?
* how do we deal with additions made by FamilySearch (like the way it handles some relationships)?
* Should the serialization spec dictate a particular RDF serialization (RDF/XML, Turtle, TriG, N-TRIPLES, etc.) or only specify the abstract triple/quad structure and expect implementers to be able to handle different formats?

## Crosswalks
Create a table of GEDCOMX elements and equivalent elements of **major** existing vocabularies
* [foaf:](http://xmlns.com/foaf/0.1/) People, especially their online presence
* [dc:](http://purl.org/dc/terms/) Documents and physical resources (what might be found in a library)
* [bio:](http://purl.org/vocab/bio/0.1/) Personal histories and events
* [sioc:](http://rdfs.org/sioc/ns) Social networks (e.g., discussion boards)
* [rel:](http://purl.org/vocab/relationship/) Structures of personal relationships
* [event:](http://purl.org/NET/c4dm/event.owl) Events and relationships between them
* [time:](http://www.w3.org/2006/time) Forms of temporal expressions (dates, ranges, intervals)
* [geo:](http://www.w3.org/2002/07/owl) A rudimentary way to express point locations (not more complex spatial/geographic phenomena)
* [vcard:](http://www.w3.org/2006/vcard/ns) Contact information

And previous semantic web ontologies for genealogy:
* [Gedcom-RDF](https://github.com/BruceMWhealton/Gedcom-RDF)
* [Genont](http://www.zandhuis.nl/sw/genealogy/)
* [Gen](https://github.com/joshhansen/vocab-gen)

Show strong matches (the surrounding ontology matches, such as properties) in **bold**; show weak matches (similar name, but little else in common) in (parentheses).

GEDCOMX Element | matching Element | used by FamilySearch API?
----------------|------------------|-----------------
gx:Person | **foaf:Person** | YES
gx:Relationship | rel:Relationship | YES
gx:SourceDescription | (dc:BibliographicResource) | YES
gx:Agent | **foaf:Agent** | YES (for users)
gx:Event | **bio:Event**, event:Event (handling of roles is different) | NO? Only facts?
gx:Document | dc:Document
gx:PlaceDescription | (geo:spatialThing) | YES
gx:Identifier | (owl:sameAs) | YES
gx:Attribution | (an assertion ontology?) | YES
gx:Note | (an assertion ontology?) | YES
gx:TextValue | unnecessary: RDF internationalizes text with the @ syntax
gx:SourceCitation | (a citation ontology?)
gx:SourceReference | (a citation ontology?)
gx:EvidenceReference | (a citation ontology?)
gx:OnlineAccount | **foaf:OnlineAccount**
gx:Address | **vcard:Address** | NO?
gx:Conclusion | (named graph?) (an assertion ontology?) | YES
gx:Subject | (an assertion ontology?)
gx:Gender | (foaf:gender) | YES
gx:Name | vcard:name | YES
gx:Fact | | YES
gx:EventRole | (event:agent)
gx:Date | (time:TemporalEntity) (xsd:DateTime) | YES
gx:PlaceReference | (event:place) (bio:place) | YES
gx:NamePart | (foaf:givenName, foaf:familyName) | YES
gx:NameForm | | YES
gx:Qualifier | (blank nodes?)
_add properties, enumerations, etc._ |
