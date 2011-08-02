* [[General Developers Guide|Developers Guide]]
* [[Conclusion Profile]]
* [Conclusion Namespace](namespaces/gxc.html)
* [[Code]]

Introduction
------------

The GEDCOM X conclusion model provides the data structures that are used for making genealogical conclusions. One of the
most common uses of the conclusion model is to build a pedigree. The GEDCOM X conclusion model is designed to encourage
sound conclusions based on strong evidence.

Data Model
----------

The following is a [[UML|http://en.wikipedia.org/wiki/Unified_Modeling_Language]] diagram of the conclusion model.
To see it closer, click on the image.

<a href="conclusion-uml.png"><img src="conclusion-uml.png" width="800" alt="Conclusion UML"/></a>

The Entities
------------

The basic building blocks of the the conclusion model are the _person_ and the _relationships_ that link persons. Persons
and relationships consist of conclusions. Examples of conclusions are names, events, and gender. For details about the
structure of person and to see an example of the person in XML and JSON, see the [Person Data Type](namespaces/gxc_person.html).
Likewise for [relationship](namespaces/gxc_relationship.html).

### Person-Relationship References ###

Relationships specify their persons via [person reference](namespaces/gxc_personReference.html). Likewise, persons specify their
relationships via the [relationship reference](namespaces/gxc_relationshipReference.html). Having references on both entities
provides for the possibility of data integrity violations. For example, a person could reference a relationship to which that person
does not belong. In the case of such a violation, the person reference on the relationship should be considered the canonical data.

Source References
-----------------

Conclusions should be supported by strong evidence. Persons and relationships link to sources via [source references](namespaces/gxs_sourceReference.html).
For more information on data references, see the [[general developers guide|Developers Guide]].

Attribution
-----------

Each conclusion supports the notion of attribution, allowing for a link to the contributor of the conclusion and an explanation
as to the reason for making the conclusion. For more information about an attribution, see the [Attribution Data Type](namespaces/gxa_attribution.html).

Record Collections
------------------

Records can be grouped into collections. For more information about record collections, see the
[Record Collection Data Type](namespaces/gxr_recordCollection.html). Records refer to their collections via
[record collection reference](namespaces/gxr_recordCollectionReference.html).
