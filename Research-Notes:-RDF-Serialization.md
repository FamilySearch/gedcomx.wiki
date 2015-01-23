# Creating an RDF Serialization of GEDCOMX

The primary goal of GEDCOMX (and GEDCOM before it) is to facilitate the sharing of genealogical information. The Semantic Web (and Linked Data) is an increasingly powerful way to connect data scattered over the web, which has great potential given the fractured nature of genealogical databases (i.e., duplicated data hosted in many different places), which is not likely to go away soon. The Semantic Web is based on the [RDF](http://www.w3.org/2011/rdf-wg/wiki/Main_Page) standard for expressing information, so it makes sense to have a way to express genealogical information in RDF. Unfortunately, past attempts to do so, such as [Gedcom-RDF](https://github.com/BruceMWhealton/Gedcom-RDF), [Genont](http://www.zandhuis.nl/sw/genealogy/), [Gen](https://github.com/joshhansen/vocab-gen), and [here](http://jay.askren.net/Projects/SemWeb/), seem to have all been aborted. Perhaps, with the backing of the relatively stable GEDCOMX model (and its use in FamilySearch), a new attempt can be more successful.

This page is intended to post ideas about how to serialize the GEDCOMX data model into RDF, leading to code in this GitHub.

