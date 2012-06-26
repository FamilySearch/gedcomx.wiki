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
that legacy GEDCOM lineage-linked data be migrated to the [[Conclusion Model]] and, as needed, to the [[Source Metadata Model]].
To learn more about how the associations between data defined by the [[Source Metadata Model]] and data defined by the
[[Conclusion Model]], see the [[Developers Guide]] and [[RDF Integration]].

The migration path is defined by using a table to map from legacy GEDCOM structures to GEDCOM X structures. Since
GEDCOM X structures are identified by a name within a specific namespace, it's necessary to supply the namespace in
the mapping table. To be concise, the namespace is shortened to `prefix:` where `prefix` represents the namespace
as follows:

Prefix|Namespace
------|---------
`gx`|`http://gedcomx.org/`
`gxc`|`http://gedcomx.org/conclusion/v1/`
`rdf`|`http://www.w3.org/1999/02/22-rdf-syntax-ns#`
`rdfs`|`http://www.w3.org/2000/01/rdf-schema#`
`dc`|`http://purl.org/dc/terms/`
`dctype`|`http://purl.org/dc/dcmitype/`
`foaf`|`http://xmlns.com/foaf/0.1/`
`contact`|`http://www.w3.org/2000/10/swap/pim/contact#`

The references to GEDCOM X structures are specified using an XPath-like syntax. Where "rdf:resource->" is
used, it means that the element is referencing another resource of the specified type.

The mapping tables are separated into "Record Structures", "Substructures", and "Primitive Elements" corresponding
to the way the structures are defined in the spec.

### Record Structures ###

#### HEADER ####

Legacy GEDCOM|GEDCOM X
-------------|--------
HEAD|main attributes (see the [GEDCOM X file format specification](https://github.com/FamilySearch/gedcomx/blob/master/specifications/file-format-specification.md))
&nbsp;&nbsp;SOUR|main attribute: User-Agent
&nbsp;&nbsp;&nbsp;&nbsp;VERS|main attribute: User-Agent
&nbsp;&nbsp;&nbsp;&nbsp;NAME|main attribute: User-Agent
&nbsp;&nbsp;&nbsp;&nbsp;CORP|main attribute: User-Agent
&nbsp;&nbsp;&nbsp;&nbsp;DATA|main attribute: User-Agent
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;DATE|main attribute: User-Agent
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;COPR|main attribute: User-Agent
&nbsp;&nbsp;DEST| n/a
&nbsp;&nbsp;DATE| main attribute: X-DC-dateSubmitted
&nbsp;&nbsp;&nbsp;&nbsp;TIME|(covered in `DATE` mapping above)
&nbsp;&nbsp;SUBM| main attribute: X-DC-creator
&nbsp;&nbsp;SUBN| n/a
&nbsp;&nbsp;FILE| main attribute: X-DC-identifier
&nbsp;&nbsp;COPR| main attribute: X-DC-rights
&nbsp;&nbsp;GEDC| main attribute: X-DC-conformsTo OR X-DC-requires
&nbsp;&nbsp;&nbsp;&nbsp;VERS|main attribute: X-DC-conformsTo OR X-DC-requires
&nbsp;&nbsp;&nbsp;&nbsp;FORM|main attribute: X-DC-conformsTo OR X-DC-requires
&nbsp;&nbsp;CHAR| main attribute: Content-Encoding
&nbsp;&nbsp;&nbsp;&nbsp;VERS| main attribute: Content-Encoding
&nbsp;&nbsp;LANG| main attribute: Content-Language
&nbsp;&nbsp;PLAC| main attribute: X-DC-spatial
&nbsp;&nbsp;&nbsp;&nbsp;FORM| main attribute: X-DC-spatial
&nbsp;&nbsp;&nbsp;&nbsp;FORM| main attribute: X-DC-spatial
&nbsp;&nbsp;NOTE| main attribute: X-DC-description

#### RECORD ####

See FAM_RECORD, INDIVIDUAL_RECORD, MULTIMEDIA_RECORD, NOTE_RECORD, REPOSITORY_RECORD, 
SOURCE_RECORD, SUBMISSION_RECORD, SUBMITTER_RECORD

#### FAM_RECORD ####

Legacy GEDCOM|GEDCOM X
-------------|--------
FAM| (the family is expressed by a set of relationships)
&nbsp;&nbsp;RESN|rdf:Description/dc:accessRights
&nbsp;&nbsp;&lt;FAMILY_EVENT_STRUCTURE>|(see FAMILY_EVENT_STRUCTURE)
&nbsp;&nbsp;HUSB|gxc:relationship[type=gx:Couple]/gxc:person1
&nbsp;&nbsp;WIFE|gxc:relationship[type=gx:Couple]/gxc:person2
&nbsp;&nbsp;CHIL|gxc:relationship[type=gx:ParentChild]/gxc:person2
&nbsp;&nbsp;NCHI|gxc:relationship[type=gx:Couple]/gxc:fact[type=gx:CountOfChildren]/gxc:original
&nbsp;&nbsp;SUBM|gxc:relationship/gx:attribution/gx:contributor[rdf:resource->foaf:Agent]
&nbsp;&nbsp;&lt;LDS_SPOUSE_SEALING>| n/a (LDS ordinances are not expressed by the GEDCOM X model, but are expressed by a proprietary model defined by FamilySearch.)
&nbsp;&nbsp;REFN|n/a
&nbsp;&nbsp;RIN|n/a
&nbsp;&nbsp;CHAN|per-entry attribute: X-DC-modified (see the [GEDCOM X file format specification](https://github.com/FamilySearch/gedcomx/blob/master/specifications/file-format-specification.md))
&nbsp;&nbsp;&lt;NOTE_STRUCTURE>|(see NOTE_STRUCTURE)
&nbsp;&nbsp;&lt;SOURCE_CITATION>|(see SOURCE_CITATION)
&nbsp;&nbsp;&lt;MULTIMEDIA_LINK>|(see MULTIMEDIA_LINK)

#### INDIVIDUAL_RECORD ####

Note: the GEDCOM X model defines `relationship` as an entity, which is the canonical place
to store relationship links between persons. To eliminate redundancy, `person` does not reference
relationships in the canonical model. (Although there could be WWW links to relationship data
when representing `person` via WWW.)

Legacy GEDCOM|GEDCOM X
-------------|--------
INDI| gxc:person
&nbsp;&nbsp;RESN|rdf:Description/dc:accessRights
&nbsp;&nbsp;NAME|gxc:person/gxc:name/gxc:primaryForm/gxc:fullText
&nbsp;&nbsp;&nbsp;&nbsp;TYPE|gxc:person/gxc:name/gx:type
&nbsp;&nbsp;&nbsp;&nbsp;NPFX|gxc:person/gxc:name/gxc:primaryForm/gxc:part[type=gx:Prefix]/gxc:text
&nbsp;&nbsp;&nbsp;&nbsp;GIVN|gxc:person/gxc:name/gxc:primaryForm/gxc:part[type=gx:Given]/gxc:text
&nbsp;&nbsp;&nbsp;&nbsp;NICK|gxc:person/gxc:name[type=gx:Nickname]/gxc:primaryForm/gxc:fullText
&nbsp;&nbsp;&nbsp;&nbsp;SPFX|n/a todo:
&nbsp;&nbsp;&nbsp;&nbsp;SURN|gxc:person/gxc:name/gxc:primaryForm/gxc:part[type=gx:Surname]/gxc:text
&nbsp;&nbsp;&nbsp;&nbsp;NSFX|gxc:person/gxc:name/gxc:primaryForm/gxc:part[type=gx:Suffix]/gxc:text
&nbsp;&nbsp;&nbsp;&nbsp;FONE|gxc:person/gxc:name/gxc:alternateForm
&nbsp;&nbsp;&nbsp;&nbsp;ROMN|gxc:person/gxc:name/gxc:alternateForm
&nbsp;&nbsp;&nbsp;&nbsp;&lt;NOTE_STRUCTURE>|(see NOTE_STRUCTURE)
&nbsp;&nbsp;&nbsp;&nbsp;&lt;SOURCE_CITATION>|(see SOURCE_CITATION)
&nbsp;&nbsp;SEX|gxc:person/gxc:gender
&nbsp;&nbsp;&lt;INDIVIDUAL_EVENT_STRUCTURE>| (see INDIVIDUAL_EVENT_STRUCTURE)
&nbsp;&nbsp;&lt;INDIVIDUAL_ATTRIBUTE_STRUCTURE>| (see INDIVIDUAL_ATTRIBUTE_STRUCTURE)
&nbsp;&nbsp;&lt;LDS_INDIVIDUAL_ORDINANCE>| n/a (LDS ordinances are not expressed by the GEDCOM X model, but are expressed by a proprietary model defined by FamilySearch.)
&nbsp;&nbsp;&lt;CHILD_TO_FAMILY_LINK>|gxc:relationship[type=gx:ParentChild]/gxc:person2
&nbsp;&nbsp;&lt;SPOUSE_TO_FAMILY_LINK>|gxc:relationship[type=gx:Couple]/gxc:person2
&nbsp;&nbsp;&lt;ASSOCIATION_STRUCTURE>|gxc:relationship[type=custom]/gxc:person1
&nbsp;&nbsp;ALIA|n/a
&nbsp;&nbsp;ANCI|n/a
&nbsp;&nbsp;DESI|n/a
&nbsp;&nbsp;RFN|gxc:person/gx:alternateId
&nbsp;&nbsp;&nbsp;&nbsp;TYPE|gxc:person/gx:alternateId/gx:type
&nbsp;&nbsp;RIN|gxc:person/rdf:ID
&nbsp;&nbsp;CHAN|gxc:relationship/gx:attribution
&nbsp;&nbsp;&nbsp;&nbsp;DATE|gxc:relationship/gx:attribution/gx:modified
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;TIME|(covered in `DATE` mapping above)
&nbsp;&nbsp;&lt;NOTE_STRUCTURE>|(see NOTE_STRUCTURE)
&nbsp;&nbsp;&lt;SOURCE_CITATION>|(see SOURCE_CITATION)
&nbsp;&nbsp;&lt;MULTIMEDIA_LINK>|(see MULTIMEDIA_LINK)

#### MULTIMEDIA_RECORD ####

Legacy GEDCOM|GEDCOM X
-------------|--------
OBJE|rdf:Description[type=dctype:Image,MovingImage,Sound,etc.]
&nbsp;&nbsp;FILE|rdf:Description/rdf:about
&nbsp;&nbsp;&nbsp;&nbsp;FORM|rdf:Description/dc:format
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;TYPE|rdf:Description/rdf:type
&nbsp;&nbsp;&nbsp;&nbsp;TITL|rdf:Description/dc:title
&nbsp;&nbsp;&nbsp;&nbsp;REFN|rdf:Description/dc:identifier
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;TYPE|rdf:Description/dc:identifier/gx:type
&nbsp;&nbsp;&nbsp;&nbsp;RIN|rdf:Description/rdf:ID
&nbsp;&nbsp;CHAN|rdf:Description
&nbsp;&nbsp;&nbsp;&nbsp;DATE|rdf:Description/dc:modified
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;TIME|(covered in `DATE` mapping above)
&nbsp;&nbsp;&lt;NOTE_STRUCTURE>|(see NOTE_STRUCTURE)
&nbsp;&nbsp;&lt;SOURCE_CITATION>|(see SOURCE_CITATION)

#### NOTE_RECORD ####

Legacy GEDCOM|GEDCOM X
-------------|--------
NOTE | gx:note

#### REPOSITORY_RECORD ####

Legacy GEDCOM|GEDCOM X
-------------|--------
REPO|foaf:Organization
&nbsp;&nbsp;NAME|foaf:Organization/foaf:name
&nbsp;&nbsp;ADDR|foaf:Organization/contact:address
&nbsp;&nbsp;PHON|foaf:Organization/foaf:phone
&nbsp;&nbsp;EMAIL|foaf:Organization/foaf:mbox
&nbsp;&nbsp;FAX|foaf:Organization/foaf:phone
&nbsp;&nbsp;WWW|foaf:Organization/foaf:homepage
&nbsp;&nbsp;&lt;NOTE_STRUCTURE>|(see NOTE_STRUCTURE)
&nbsp;&nbsp;REFN|n/a
&nbsp;&nbsp;RIN|n/a
&nbsp;&nbsp;CHAN|per-entry attribute: X-DC-modified (see the [GEDCOM X file format specification](https://github.com/FamilySearch/gedcomx/blob/master/specifications/file-format-specification.md))

#### SOURCE_RECORD ####

Legacy GEDCOM|GEDCOM X
-------------|--------
SOUR|rdf:Description[@rdf:ID="1"]
&nbsp;&nbsp;DATA|rdf:Description[@rdf:ID="1"]/rdf:about->rdf:Description[@rdf:ID="2"]
&nbsp;&nbsp;&nbsp;&nbsp;EVEN|rdf:Description[@rdf:ID="2"]/gx:recordType
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;DATE|rdf:Description[@rdf:ID="2"]/dc:temporal
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;PLAC|rdf:Description[@rdf:ID="2"]/dc:spatial
&nbsp;&nbsp;&nbsp;&nbsp;AGNC|rdf:Description[@rdf:ID="2"]/dc:publisher
&nbsp;&nbsp;&nbsp;&nbsp;&lt;NOTE_STRUCTURE>|(see NOTE_STRUCTURE)
&nbsp;&nbsp;AUTH|rdf:Description[@rdf:ID="1"]/dc:creator
&nbsp;&nbsp;TITL|rdf:Description[@rdf:ID="1"]/dc:title
&nbsp;&nbsp;ABBR|rdf:Description[@rdf:ID="1"]/dc:alternative
&nbsp;&nbsp;PUBL|rdf:Description[@rdf:ID="1"]/dc:description
&nbsp;&nbsp;TEXT|todo
&nbsp;&nbsp;REPO|rdf:Description[@rdf:ID="1"]/dc:isPartOf->foaf:Organization
&nbsp;&nbsp;&nbsp;&nbsp;&lt;NOTE_STRUCTURE>|For the case this REPO represents an inline repository definition: foaf:Organization[@rdf:ID="3"]/dc:description<br\>For cases this REPO references a &lt;REPOSITORY_RECORD>: map as part of the other notes associate with this &lt;SOURCE_RECORD>
&nbsp;&nbsp;&nbsp;&nbsp;CALN|rdf:Description[@rdf:ID="1"]/dc:identifier
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;MEDI|rdf:Description[@rdf:ID="1"]/rdf:type
&nbsp;&nbsp;REFN|n/a
&nbsp;&nbsp;RIN|n/a
&nbsp;&nbsp;CHAN|per-entry attribute: X-DC-modified (see the [GEDCOM X file format specification](https://github.com/FamilySearch/gedcomx/blob/master/specifications/file-format-specification.md))
&nbsp;&nbsp;&lt;NOTE_STRUCTURE>|(see NOTE_STRUCTURE)
&nbsp;&nbsp;&lt;MULTIMEDIA_LINK>|(see MULTIMEDIA_LINK)

#### SUBMISSION_RECORD ####

Legacy GEDCOM|GEDCOM X
-------------|--------
SUBN|n/a

#### SUBMITTER_RECORD ####

Legacy GEDCOM|GEDCOM X
-------------|--------
SUBM|foaf:Person
&nbsp;&nbsp;NAME|foaf:Person/foaf:name
&nbsp;&nbsp;ADDR|foaf:Person/contact:address
&nbsp;&nbsp;PHON|foaf:Person/foaf:phone
&nbsp;&nbsp;EMAIL|foaf:Person/foaf:mbox
&nbsp;&nbsp;FAX|foaf:Person/foaf:phone
&nbsp;&nbsp;WWW|foaf:Person/foaf:homepage
&nbsp;&nbsp;&lt;MULTIMEDIA_LINK>|(see MULTIMEDIA_LINK)
&nbsp;&nbsp;LANG|foaf:Person/dc:language
&nbsp;&nbsp;RFN|n/a
&nbsp;&nbsp;RIN|n/a
&nbsp;&nbsp;&lt;NOTE_STRUCTURE>|(see NOTE_STRUCTURE)
&nbsp;&nbsp;CHAN|per-entry attribute: X-DC-modified (see the [GEDCOM X file format specification](https://github.com/FamilySearch/gedcomx/blob/master/specifications/file-format-specification.md))

### Substructures ###

#### ADDRESS_STRUCTURE ####

Legacy GEDCOM|GEDCOM X
-------------|--------
ADDR|rdf:Description/contact:street
&nbsp;&nbsp;ADR1|rdf:Description/contact:street2
&nbsp;&nbsp;ADR2|rdf:Description/contact:street3
&nbsp;&nbsp;ADR3|rdf:Description/contact:street3
&nbsp;&nbsp;CITY|rdf:Description/contact:city
&nbsp;&nbsp;STAE|rdf:Description/contact:stateOrProvince
&nbsp;&nbsp;POST|rdf:Description/contact:postalCode
&nbsp;&nbsp;CTRY|rdf:Description/contact:country
PHON|rdf:Description/foaf:phone
EMAIL|rdf:Description/foaf:mbox
FAX|rdf:Description/foaf:phone
WWW|rdf:Description/foaf:homepage

#### ASSOCIATION_STRUCTURE ####

Legacy GEDCOM|GEDCOM X
-------------|--------
ASSO|gxc:relationship
&nbsp;&nbsp;RELA|gxc:relationship/gx:type

#### CHANGE_DATE ####

Legacy GEDCOM|GEDCOM X
-------------|--------
CHAN|becomes per-entry attribute for the containing entity: X-DC-modified (see the [GEDCOM X file format specification](https://github.com/FamilySearch/gedcomx/blob/master/specifications/file-format-specification.md))

#### CHILD_TO_FAMILY_LINK ####

Legacy GEDCOM|GEDCOM X
-------------|--------
FAMC|gxc:relationship[type=gxc:ParentChild]
&nbsp;&nbsp;PEDI|gxc:relationship[type=gxc:ParentChild]/gxc:fact/gx:type
&nbsp;&nbsp;STAT|n/a todo:

#### EVENT_DETAIL ####

Legacy GEDCOM|GEDCOM X
-------------|--------
TYPE|gxc:fact/gx:type
DATE|gxc:fact/gxc:date
&lt;PLACE_STRUCTURE>|(see PLACE_STRUCTURE)
&lt;ADDRESS_STRUCTURE>|n/a todo:
AGNC|rdf:Description/dc:publisher
RELI|n/a todo:
CAUS|n/a todo:
RESN|rdf:Description/dc:accessRights
&nbsp;&nbsp;&lt;NOTE_STRUCTURE>|(see NOTE_STRUCTURE)
&nbsp;&nbsp;&lt;SOURCE_CITATION>|(see SOURCE_CITATION)
&nbsp;&nbsp;&lt;MULTIMEDIA_LINK>|(see MULTIMEDIA_LINK)

#### FAMILY_EVENT_DETAIL ####

Legacy GEDCOM|GEDCOM X
-------------|--------
HUSB|gxc:relationship/gxc:person1
&nbsp;&nbsp;AGE|gxc:person/gxc:fact[type=gx:Age]
WIFE|gxc:relationship/gxc:person2
&nbsp;&nbsp;AGE|gxc:person/gxc:fact[type=gx:Age]
&lt;EVENT_DETAIL>|(see EVENT_DETAIL)

#### FAMILY_EVENT_STRUCTURE ####

Legacy GEDCOM|GEDCOM X
-------------|--------
ANUL|gxc:relationship[type=gx:Couple]/gxc:fact[type=gx:Annulment]
CENS|gxc:relationship[type=gx:Couple]/gxc:fact[type=gx:Census]
DIV|gxc:relationship[type=gx:Couple]/gxc:fact[type=gx:Divorce]
DIVF|gxc:relationship[type=gx:Couple]/gxc:fact[type=gx:DivorceFiling]
ENGA|gxc:relationship[type=gx:Couple]/gxc:fact[type=gx:Engagement]
MARB|gxc:relationship[type=gx:Couple]/gxc:fact[type=gx:MarriageBanns]
MARC|gxc:relationship[type=gx:Couple]/gxc:fact[type=gx:MarriageContract]
MARR|gxc:relationship[type=gx:Couple]/gxc:fact[type=gx:Marriage]
MARL|gxc:relationship[type=gx:Couple]/gxc:fact[type=gx:MarriageLicense]
RESI|gxc:relationship[type=gx:Couple]/gxc:fact[type=gx:Residence]

#### INDIVIDUAL_ATTRIBUTE_STRUCTURE ####

Legacy GEDCOM|GEDCOM X
-------------|--------
CAST|gxc:fact[type=gx:CasteName]/gxc:original
DSCR|gxc:fact[type=gx:PhysicalDescription]/gxc:original
EDUC|gxc:fact[type=gx:Education]/gxc:original
IDNO|gxc:fact[type=gx:NationalId]/gxc:original
NATI|gxc:fact[type=gx:Nationality]/gxc:original
NCHI|gxc:fact[type=gx:CountOfChildren]/gxc:original
NMR|gxc:fact[type=gx:CountOfMarriages]/gxc:original
OCCU|gxc:fact[type=gx:Occupation]/gxc:original
PROP|gxc:fact[type=gx:Property]/gxc:original
RELI|gxc:fact[type=gx:Religion]/gxc:original
RESI|gxc:fact[type=gx:Residence]/gxc:original
SSN|gxc:fact[type=gx:SocialSecurityNumber]/gxc:original
TITL|gxc:fact[type=gx:TitleOfNobility]/gxc:original
FACT|gxc:fact[type=custom]/gxc:original

#### INDIVIDUAL_EVENT_DETAIL ####

Legacy GEDCOM|GEDCOM X
-------------|--------
&lt;EVENT_DETAIL>|(see EVENT_DETAIL)
&nbsp;&nbsp;AGE|n/a todo:


#### INDIVIDUAL_EVENT_STRUCTURE ####

Legacy GEDCOM|GEDCOM X
-------------|--------
BIRT|gxc:fact[type=gx:Birth]/gxc:original
CHR|gxc:fact[type=gx:Christening]/gxc:original
DEAT|gxc:fact[type=gx:Death]/gxc:original
BURI|gxc:fact[type=gx:Burial]/gxc:original
CREM|gxc:fact[type=gx:CasteName]/gxc:original
ADOP|gxc:relationship/gxc:fact[type=gx:Adopted]
BAPM|gxc:fact[type=gx:Baptism]/gxc:original
BARM|gxc:fact[type=gx:BarMitzvah]/gxc:original
BASM|gxc:fact[type=gx:BatMitzvah]/gxc:original
BLES|gxc:fact[type=gx:Blessing]/gxc:original
CHRA|gxc:fact[type=gx:AdultChristening]/gxc:original
CONF|gxc:fact[type=gx:Confirmation]/gxc:original
FCOM|gxc:fact[type=gx:FirstCommunion]/gxc:original
ORDN|gxc:fact[type=gx:Ordination]/gxc:original
NATU|gxc:fact[type=gx:Naturalization]/gxc:original
EMIG|gxc:fact[type=gx:Emigration]/gxc:original
IMMI|gxc:fact[type=gx:Immigration]/gxc:original
CENS|gxc:fact[type=gx:Census]/gxc:original
PROB|gxc:fact[type=gx:Probate]/gxc:original
WILL|gxc:fact[type=gx:Will]/gxc:original
GRAD|gxc:fact[type=gx:Education]/gxc:original
RETI|gxc:fact[type=gx:Retirement]/gxc:original
EVEN|gxc:fact[type=custom]/gxc:original

#### LDS_INDIVIDUAL_ORDINANCE ####

Not applicable. LDS ordinances are not expressed by the GEDCOM X model, but are expressed by a proprietary model defined by FamilySearch.

#### LDS_SPOUSE_SEALING ####

Not applicable. LDS ordinances are not expressed by the GEDCOM X model, but are expressed by a proprietary model defined by FamilySearch.

#### MULTIMEDIA_LINK ####

Legacy GEDCOM|GEDCOM X
-------------|--------
OBJE|gx:source
&nbsp;&nbsp;FILE|gx:source/rdf:resource
&nbsp;&nbsp;&nbsp;&nbsp;FORM|gx:source/gx:type
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;MEDI|n/a (covered in 'FORM' above)
&nbsp;&nbsp;&nbsp;&nbsp;TITL|n/a todo:

#### NOTE_STRUCTURE ####

Legacy GEDCOM|GEDCOM X
-------------|--------
NOTE|gx:note

#### PERSONAL_NAME_PIECES ####

Legacy GEDCOM|GEDCOM X
-------------|--------
NPFX|gxc:part[type=gx:Prefix]/gxc:text
GIVN|gxc:part[type=gx:Given]/gxc:text
NICK|gxc:name[type=gx:Nickname]/gxc:primaryForm/gxc:fullText
SPFX|n/a todo:
SURN|gxc:part[type=gx:Surname]/gxc:text
NSFX|gxc:part[type=gx:Suffix]/gxc:text

#### PERSONAL_NAME_STRUCTURE ####

Legacy GEDCOM|GEDCOM X
-------------|--------
NAME|gxc:name/gxc:primaryForm/gxc:fullText
&nbsp;&nbsp;TYPE|gxc:name/gx:type
&nbsp;&nbsp;NPFX|gxc:name/gxc:primaryForm/gxc:part[type=gx:Prefix]/gxc:text
&nbsp;&nbsp;GIVN|gxc:name/gxc:primaryForm/gxc:part[type=gx:Given]/gxc:text
&nbsp;&nbsp;NICK|gxc:name[type=gx:Nickname]/gxc:primaryForm/gxc:fullText
&nbsp;&nbsp;SPFX|n/a todo:
&nbsp;&nbsp;SURN|gxc:name/gxc:primaryForm/gxc:part[type=gx:Surname]/gxc:text
&nbsp;&nbsp;NSFX|gxc:name/gxc:primaryForm/gxc:part[type=gx:Suffix]/gxc:text
&nbsp;&nbsp;FONE|gxc:name/gxc:alternateForm
&nbsp;&nbsp;ROMN|gxc:name/gxc:alternateForm

#### PLACE_STRUCTURE ####

Legacy GEDCOM|GEDCOM X
-------------|--------
PLAC|gxc:place/gxc:original
&nbsp;&nbsp;FORM|n/a
&nbsp;&nbsp;FONE|n/a
&nbsp;&nbsp;ROMN|n/a
&nbsp;&nbsp;MAP|n/a

#### SOURCE_CITATION ####

Note that GEDCOM X does not support "inline" sources, so these structures must be described using the SOURCE_RECORD mapping.

Legacy GEDCOM|GEDCOM X
-------------|--------
SOUR|gx:source/rdf:resource

#### SOURCE_REPOSITORY_CITATION ####

See "REPOSITORY_RECORD".

#### SPOUSE_TO_FAMILY_LINK ####

Legacy GEDCOM|GEDCOM X
-------------|--------
FAMS|gxc:relationship[type=gxc:Couple]

### Primitive Elements ###

See mappings defined above as needed.
