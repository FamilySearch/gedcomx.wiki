Introduction
------------

This document details how the structures and model defined by legacy GEDCOM are handled by GEDCOM X. The
migration path specified here references the [GEDCOM 5.5.1](./GEDCOM-5.5.1.pdf) specification.

Legacy GEDCOM Grammar
---------------------

The legacy GEDCOM grammar (see chapter 1 of [the spec](./GEDCOM-5.5.1.pdf)) defines the structure of a GEDCOM
file by specifying the valid character sequences of the file, the constraints of those character sequences,
and the structural meaning of those sequences.

GEDCOM X leverages existing industry standards for defining a valid syntax for its data structures and their
digital representations. The documentation for the GEDCOM X specification typically uses [XML](http://en.wikipedia.org/wiki/Xml)
as its preferred format for examples, and it is recommended that XML be used whenever portability is a concern, such
as when writing data to a file using the [[File Format]]. The documentation for the data types provides examples in
both XML and [JSON](http://en.wikipedia.org/wiki/Json). Whatever syntax is used to represent the structured data,
producers and consumers use [media types](http://en.wikipedia.org/wiki/Internet_media_type) to identify the format.

### "Pointers" and "xref_IDs" ###

The legacy GEDCOM grammar also defines the concept of an `xref_ID` which is used to apply an identifier to a
piece of data (i.e. "record") that can be used to reference that data from other data using a "pointer".

GEDCOM X leverages the [Resource Description Framework (RDF)](http://www.w3.org/TR/2004/REC-rdf-primer-20040210/) to
identify and reference resources using the `rdf:ID` attribute and the `rdf:resource` attribute respectively. For
more information, see the [[Developers Guide]].

Lineage-Linked Data
-------------------

The legacy GEDCOM specification defines a model and structure for representing "lineage-linked" data. It is recommended
that legacy GEDCOM lineage-linked data be migrated to the [[Conclusion Model]] and, as needed, to the [[Metadata Model]].
To learn more about how the associations between data defined by the [[Metadata Model]] and data defined by the
[[Conclusion Model]], see the [[Developers Guide]] and [[RDF Integration]].

The migration path is defined by using a table to map from legacy GEDCOM structures to GEDCOM X structures. Since
GEDCOM X structures are identified by a name within a specific namespace, it's necessary to supply the namespace in
the mapping table. To be concise, the namespace is shortened to `prefix:` where `prefix` represents the namespace
as follows:

Prefix|Namespace
------|---------
`gxt`|`http://gedcomx.org/types/`
`gxc`|`http://gedcomx.org/conclusion/v1/`
`rdf`|`http://www.w3.org/1999/02/22-rdf-syntax-ns#`
`rdfs`|`http://www.w3.org/2000/01/rdf-schema#`
`dc`|`http://purl.org/dc/terms/`
`dctype`|`http://purl.org/dc/dcmitype/`
`foaf`|`http://xmlns.com/foaf/0.1/`

The references to GEDCOM X structures are specified using an XPath-like syntax. Where "rdf:resource->" is
used, it means that the element is referencing another resource of the specified type.

The mapping tables are separated into "Record Structures", "Substructures", and "Primitive Elements" corresponding
to the way the structures are defined in the spec.

### Record Structures ###

#### HEADER ####

Legacy GEDCOM|GEDCOM X
-------------|--------
HEAD|rdf:RDF/rdf:Description[type=dctype:Dataset]
&nbsp;&nbsp;SOUR|rdf:RDF/rdf:Description[type=dctype:Dataset]/dc:source[rdf:resource->rdf:Description]
&nbsp;&nbsp;&nbsp;&nbsp;VERS|rdf:RDF/rdf:Description[type=foaf:Agent]/dc:hasVersion
&nbsp;&nbsp;&nbsp;&nbsp;NAME|rdf:RDF/rdf:Description[type=foaf:Agent]/dc:title
&nbsp;&nbsp;&nbsp;&nbsp;CORP|rdf:RDF/rdf:Description[type=foaf:Agent]/dc:creator[rdf:resource->foaf:Organization]
&nbsp;&nbsp;&nbsp;&nbsp;DATA|rdf:RDF/rdf:Description[type=foaf:Agent]/dc:source[rdf:resource->rdf:Description]
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;DATE|rdf:RDF/rdf:Description/dc:issued
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;COPR|rdf:RDF/rdf:Description/dc:rights
&nbsp;&nbsp;DEST|rdf:RDF/rdf:Description[type=dctype:Dataset]/dc:source[rdf:resource->rdf:Description]
&nbsp;&nbsp;DATE|rdf:RDF/rdf:Description[type=dctype:Dataset]/dc:created
&nbsp;&nbsp;&nbsp;&nbsp;TIME|(covered in `DATE` mapping above)
&nbsp;&nbsp;SUBM|rdf:RDF/rdf:Description[type=dctype:Dataset]/dc:contributor[rdf:resource->foaf:Agent]
&nbsp;&nbsp;SUBN|rdf:RDF/rdf:Description[type=dctype:Dataset]/dc:isPartOf[rdf:resource->dctype:Collection]
&nbsp;&nbsp;FILE|rdf:RDF/rdf:Description[type=dctype:Dataset]/dc:identifier
&nbsp;&nbsp;COPR|rdf:RDF/rdf:Description[type=dctype:Dataset]/dc:rights
&nbsp;&nbsp;GEDC|rdf:RDF/rdf:Description[type=dctype:Dataset]/rdfs:isDefinedBy[rdf:resource->rdf:Description]
&nbsp;&nbsp;&nbsp;&nbsp;VERS|rdf:RDF/rdf:Description/dc:hasVersion
&nbsp;&nbsp;&nbsp;&nbsp;FORM|rdf:RDF/rdf:Description/dc:identifier
&nbsp;&nbsp;CHAR|n/a
&nbsp;&nbsp;&nbsp;&nbsp;VERS|n/a
&nbsp;&nbsp;LANG|rdf:RDF/rdf:Description[type=dctype:Dataset]/dc:language
&nbsp;&nbsp;PLAC|rdf:RDF/rdf:Description[type=dctype:Dataset]/dc:spatial
&nbsp;&nbsp;&nbsp;&nbsp;FORM|(covered in `PLAC` mapping above)
&nbsp;&nbsp;&nbsp;&nbsp;FORM|(covered in `PLAC` mapping above)
&nbsp;&nbsp;NOTE|rdf:RDF/rdf:Description[type=dctype:Dataset]/dc:description

#### RECORD ####

todo:

#### FAM_RECORD ####

todo:

#### INDIVIDUAL_RECORD ####

todo:

#### MULTIMEDIA_RECORD ####

todo:

#### NOTE_RECORD ####

todo:

#### REPOSITORY_RECORD ####

todo:

#### SOURCE_RECORD ####

todo:

#### SUBMISSION_RECORD ####

todo:

#### SUBMITTER_RECORD ####

todo:


### Substructures ###

#### ADDRESS_STRUCTURE ####

todo:

#### ASSOCIATION_STRUCTURE ####

todo:

#### CHANGE_DATE ####

todo:

#### CHILD_TO_FAMILY_LINK ####

todo:

#### EVENT_DETAIL ####

todo:

#### FAMILY_EVENT_DETAIL ####

todo:

#### FAMILY_EVENT_STRUCTURE ####

todo:

#### INDIVIDUAL_ATTRIBUTE_STRUCTURE ####

todo:

#### INDIVIDUAL_EVENT_DETAIL ####

todo:

#### INDIVIDUAL_EVENT_STRUCTURE ####

todo:

#### LDS_INDIVIDUAL_ORDINANCE ####

todo:

#### LDS_SPOUSE_SEALING ####

todo:

#### MULTIMEDIA_LINK ####

todo:

#### NOTE_STRUCTURE ####

todo:

#### PERSONAL_NAME_PIECES ####

todo:

#### PERSONAL_NAME_STRUCTURE ####

todo:

#### PLACE_STRUCTURE ####

todo:

#### SOURCE_CITATION ####

todo:

#### SOURCE_REPOSITORY_CITATION ####

todo:

#### SPOUSE_TO_FAMILY_LINK ####

todo:

### Primitive Elements ###

todo:
