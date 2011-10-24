* [[General Developers Guide|Developers Guide]]
* [Conclusion Namespace](namespaces/gxc.html)
* [Common Namespace](namespaces/gx.html)
* [[Code]]

Introduction
------------

The GEDCOM X conclusion model provides the data structures that are used for making genealogical conclusions. One of the
most common uses of the conclusion model is to build a pedigree. The GEDCOM X conclusion model is designed to encourage
sound conclusions based on strong evidence.

#### Open Issues ####

Open issues for the conclusion model are managed using the [GitHub issue tracker](https://github.com/FamilySearch/gedcomx/issues?labels=conclusion&state=open)

Data Model
----------

The following is a [[UML|http://en.wikipedia.org/wiki/Unified_Modeling_Language]] diagram of the conclusion model.
To see it closer, click on the image.

<a href="conclusion-uml.png"><img src="conclusion-uml.png" width="800" alt="Conclusion UML"/></a>

The Entities
------------

The basic building blocks of the the conclusion model are the _person_ and the _relationships_ that link persons. Persons
and relationships consist of conclusions. Examples of conclusions are names, events, and gender. For details about the
structure of person and to see an example of the person in XML and JSON, see the [Person Data Type](namespaces/gxc_Person.html).
Likewise for [relationship](namespaces/gxc_Relationship.html).

The GEDCOM X model also defines a [pedigree node](namespaces/gxc_el_pedigreeNode.html) which consists of a couple relationship
and a list of child relationships. This entity is provided for the convenience of building family-based pedigrees and as a place to put
family-specific information.

Source References
-----------------

Conclusions should be supported by strong evidence. Persons and relationships link to sources via
[resource references](namespaces/gx_ResourceReference.html). For more information on data references, see the
[[general developers guide|Developers Guide]].

Open Issues
-----------


