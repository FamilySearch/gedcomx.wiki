### Quick Links ###

* [[General Developers Guide|Developers Guide]]
* [Conclusion Model Elements and Types](http://www.gedcomx.org/gxc.html)
* [[Code]]

Introduction
------------

The GEDCOM X conclusion model provides the data structures that are used to model genealogical conclusions.
Sound conclusions include the evidence that was gathered from the relevant information and a record of the analysis that was done
to arrive at the conclusion.

#### Open Issues ####

Open issues for the conclusion model are managed using the [GitHub issue tracker](https://github.com/FamilySearch/gedcomx/issues?labels=conclusion&state=open)

Data Model
----------

The following is a [[UML|http://en.wikipedia.org/wiki/Unified_Modeling_Language]] diagram of the conclusion model.
To see it closer, click on the image.

<a href="conclusion-uml.png"><img src="conclusion-uml.png" width="740" alt="Conclusion UML"/></a>

The Entities
------------

The basic building blocks of the the conclusion model are the _person_ and the _relationships_ that connect persons. Persons
and relationships are made up of other conclusions like names, facts, and genders. For details about the
structure of person and to see an example of the person in XML and JSON, see the [Person Data Type](http://www.gedcomx.org/gxc_Person.html).
Likewise for [relationship](http://www.gedcomx.org/gxc_Relationship.html).

Source References
-----------------

Conclusions should be supported by strong evidence. Persons and relationships link to sources via
[source references](http://www.gedcomx.org/gxc_SourceReference.html). For more information on data references, see the
[[general developers guide|Developers Guide]].

