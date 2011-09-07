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
`vcard`|`http://www.w3.org/2006/vcard/ns#`

The references to GEDCOM X structures are specified using an XPath-like syntax. Where "rdf:resource->" is
used, it means that the element is referencing another resource of the specified type.

The mapping tables are separated into "Record Structures", "Substructures", and "Primitive Elements" corresponding
to the way the structures are defined in the spec.

### Record Structures ###

#### HEADER ####

Legacy GEDCOM|GEDCOM X
-------------|--------
HEAD|rdf:Description[type=dctype:Dataset]
&nbsp;&nbsp;SOUR|rdf:Description[type=dctype:Dataset]/dc:source[rdf:resource->rdf:Description]
&nbsp;&nbsp;&nbsp;&nbsp;VERS|rdf:Description[type=foaf:Agent]/dc:hasVersion
&nbsp;&nbsp;&nbsp;&nbsp;NAME|rdf:Description[type=foaf:Agent]/dc:title
&nbsp;&nbsp;&nbsp;&nbsp;CORP|rdf:Description[type=foaf:Agent]/dc:creator[rdf:resource->foaf:Organization]
&nbsp;&nbsp;&nbsp;&nbsp;DATA|rdf:Description[type=foaf:Agent]/dc:source[rdf:resource->rdf:Description]
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;DATE|rdf:Description/dc:issued
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;COPR|rdf:Description/dc:rights
&nbsp;&nbsp;DEST|rdf:Description[type=dctype:Dataset]/dc:source[rdf:resource->rdf:Description]
&nbsp;&nbsp;DATE|rdf:Description[type=dctype:Dataset]/dc:created
&nbsp;&nbsp;&nbsp;&nbsp;TIME|(covered in `DATE` mapping above)
&nbsp;&nbsp;SUBM|rdf:Description[type=dctype:Dataset]/dc:contributor[rdf:resource->foaf:Agent]
&nbsp;&nbsp;SUBN|rdf:Description[type=dctype:Dataset]/dc:isPartOf[rdf:resource->dctype:Collection]
&nbsp;&nbsp;FILE|rdf:Description[type=dctype:Dataset]/dc:identifier
&nbsp;&nbsp;COPR|rdf:Description[type=dctype:Dataset]/dc:rights
&nbsp;&nbsp;GEDC|rdf:Description[type=dctype:Dataset]/rdfs:isDefinedBy[rdf:resource->rdf:Description]
&nbsp;&nbsp;&nbsp;&nbsp;VERS|rdf:Description/dc:hasVersion
&nbsp;&nbsp;&nbsp;&nbsp;FORM|rdf:Description/dc:identifier
&nbsp;&nbsp;CHAR|n/a
&nbsp;&nbsp;&nbsp;&nbsp;VERS|n/a
&nbsp;&nbsp;LANG|rdf:Description[type=dctype:Dataset]/dc:language
&nbsp;&nbsp;PLAC|rdf:Description[type=dctype:Dataset]/dc:spatial
&nbsp;&nbsp;&nbsp;&nbsp;FORM|(covered in `PLAC` mapping above)
&nbsp;&nbsp;&nbsp;&nbsp;FORM|(covered in `PLAC` mapping above)
&nbsp;&nbsp;NOTE|rdf:Description[type=dctype:Dataset]/dc:description

#### RECORD ####

See FAM_RECORD, INDIVIDUAL_RECORD, MULTIMEDIA_RECORD, NOTE_RECORD, REPOSITORY_RECORD, 
SOURCE_RECORD, SUBMISSION_RECORD, SUBMITTER_RECORD

#### FAM_RECORD ####

Note: there is currently no structure for a "family" in GEDCOM X. The legacy GEDCOM family
record is normalized into its constituent relationships.

Legacy GEDCOM|GEDCOM X
-------------|--------
FAM| n/a todo:
&nbsp;&nbsp;RESN|rdf:Description/dc:accessRights
&nbsp;&nbsp;&lt;FAMILY_EVENT_STRUCTURE>|(see FAMILY_EVENT_STRUCTURE)
&nbsp;&nbsp;HUSB|gxc:relationship[type=gxt:Couple]/gxc:person1
&nbsp;&nbsp;WIFE|gxc:relationship[type=gxt:Couple]/gxc:person2
&nbsp;&nbsp;CHIL|gxc:relationship[type=gxt:ParentChild]/gxc:person2
&nbsp;&nbsp;NCHI| n/a todo:
&nbsp;&nbsp;SUBM|gxc:relationship/gx:attribution/gx:contributor[rdf:resource->foaf:Agent]
&nbsp;&nbsp;&lt;LDS_SPOUSE_SEALING>| n/a (LDS ordinances are not expressed by the GEDCOM X model, but are expressed by a proprietary model defined by FamilySearch.)
&nbsp;&nbsp;REFN|gxc:relationship/gx:alternateId
&nbsp;&nbsp;&nbsp;&nbsp;TYPE|gxc:relationship/gx:alternateId/gx:type
&nbsp;&nbsp;RIN|gxc:relationship/rdf:ID
&nbsp;&nbsp;CHAN|gxc:relationship/gx:attribution
&nbsp;&nbsp;&nbsp;&nbsp;DATE|gxc:relationship/gx:attribution/gx:modified
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;TIME|(covered in `DATE` mapping above)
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
&nbsp;&nbsp;&nbsp;&nbsp;NPFX|gxc:person/gxc:name/gxc:primaryForm/gxc:part[type=gxt:Prefix]/gxc:text
&nbsp;&nbsp;&nbsp;&nbsp;GIVN|gxc:person/gxc:name/gxc:primaryForm/gxc:part[type=gxt:Given]/gxc:text
&nbsp;&nbsp;&nbsp;&nbsp;NICK|gxc:person/gxc:name[type=gxt:Nickname]/gxc:primaryForm/gxc:fullText
&nbsp;&nbsp;&nbsp;&nbsp;SPFX|n/a todo:
&nbsp;&nbsp;&nbsp;&nbsp;SURN|gxc:person/gxc:name/gxc:primaryForm/gxc:part[type=gxt:Surname]/gxc:text
&nbsp;&nbsp;&nbsp;&nbsp;NSFX|gxc:person/gxc:name/gxc:primaryForm/gxc:part[type=gxt:Suffix]/gxc:text
&nbsp;&nbsp;&nbsp;&nbsp;FONE|gxc:person/gxc:name/gxc:alternateForm
&nbsp;&nbsp;&nbsp;&nbsp;ROMN|gxc:person/gxc:name/gxc:alternateForm
&nbsp;&nbsp;&nbsp;&nbsp;&lt;NOTE_STRUCTURE>|(see NOTE_STRUCTURE)
&nbsp;&nbsp;&nbsp;&nbsp;&lt;SOURCE_CITATION>|(see SOURCE_CITATION)
&nbsp;&nbsp;SEX|gxc:person/gxc:gender
&nbsp;&nbsp;&lt;INDIVIDUAL_EVENT_STRUCTURE>| (see INDIVIDUAL_EVENT_STRUCTURE)
&nbsp;&nbsp;&lt;INDIVIDUAL_ATTRIBUTE_STRUCTURE>| (see INDIVIDUAL_ATTRIBUTE_STRUCTURE)
&nbsp;&nbsp;&lt;LDS_INDIVIDUAL_ORDINANCE>| n/a (LDS ordinances are not expressed by the GEDCOM X model, but are expressed by a proprietary model defined by FamilySearch.)
&nbsp;&nbsp;&lt;CHILD_TO_FAMILY_LINK>|gxc:relationship[type=gxt:ParentChild]/gxc:person2
&nbsp;&nbsp;&lt;SPOUSE_TO_FAMILY_LINK>|gxc:relationship[type=gxt:Couple]/gxc:person2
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

todo: model notes. see https://github.com/FamilySearch/gedcomx/issues/23

#### REPOSITORY_RECORD ####

Legacy GEDCOM|GEDCOM X
-------------|--------
REPO|rdf:Description
&nbsp;&nbsp;NAME|rdf:Description/vcard:organization-name
&nbsp;&nbsp;ADDR|rdf:Description/vcard:addr[rdf:resource->rdf:Description]
&nbsp;&nbsp;PHON|rdf:Description/vcard:tel
&nbsp;&nbsp;EMAIL|rdf:Description/vcard:email
&nbsp;&nbsp;FAX|rdf:Description/vcard:tel[type=vcard:Fax]
&nbsp;&nbsp;WWW|rdf:Description/rdf:about
&nbsp;&nbsp;&nbsp;&nbsp;REFN|rdf:Description/dc:identifier
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;TYPE|rdf:Description/dc:identifier/gx:type
&nbsp;&nbsp;&nbsp;&nbsp;RIN|rdf:Description/rdf:ID
&nbsp;&nbsp;CHAN|rdf:Description
&nbsp;&nbsp;&nbsp;&nbsp;DATE|rdf:Description/dc:modified
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;TIME|(covered in `DATE` mapping above)
&nbsp;&nbsp;&lt;NOTE_STRUCTURE>|(see NOTE_STRUCTURE)

#### SOURCE_RECORD ####

Legacy GEDCOM|GEDCOM X
-------------|--------
SOUR|rdf:Description
&nbsp;&nbsp;DATA|rdf:Description/rdf:about->rdf:Description
&nbsp;&nbsp;&nbsp;&nbsp;EVEN|rdf:Description/gxr:recordType
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;DATE|rdf:Description/dc:temporal
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;PLAC|rdf:Description/dc:spatial
&nbsp;&nbsp;&nbsp;&nbsp;AGNC|rdf:Description/dc:publisher
&nbsp;&nbsp;&nbsp;&nbsp;&lt;NOTE_STRUCTURE>|(see NOTE_STRUCTURE)
&nbsp;&nbsp;AUTH|rdf:Description/dc:creator
&nbsp;&nbsp;TITL|rdf:Description/dc:title
&nbsp;&nbsp;ABBR|rdf:Description/dc:alternative
&nbsp;&nbsp;PUBL|rdf:Description/dc:description
&nbsp;&nbsp;TEXT|rdf:Description/dc:abstract
&nbsp;&nbsp;REPO|rdf:Description/dc:isPartOf
&nbsp;&nbsp;&nbsp;&nbsp;CALN|rdf:Description/dc:identifier
&nbsp;&nbsp;REFN|rdf:Description/dc:identifier
&nbsp;&nbsp;&nbsp;&nbsp;TYPE|rdf:Description/dc:identifier/gx:type
&nbsp;&nbsp;RIN|rdf:Description/rdf:ID
&nbsp;&nbsp;CHAN|rdf:Description
&nbsp;&nbsp;&nbsp;&nbsp;DATE|rdf:Description/dc:modified
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;TIME|(covered in `DATE` mapping above)
&nbsp;&nbsp;&lt;NOTE_STRUCTURE>|(see NOTE_STRUCTURE)
&nbsp;&nbsp;&lt;MULTIMEDIA_LINK>|(see MULTIMEDIA_LINK)

#### SUBMISSION_RECORD ####

Legacy GEDCOM|GEDCOM X
-------------|--------
SUBN|rdf:Description
&nbsp;&nbsp;SUBM|rdf:Description/dc:contributor[rdf:resource->foaf:Agent]
&nbsp;&nbsp;FAMF|rdf:Description/dc:description
&nbsp;&nbsp;TEMP|n/a
&nbsp;&nbsp;ANCE|n/a
&nbsp;&nbsp;DESC|n/a
&nbsp;&nbsp;ORDI|n/a
&nbsp;&nbsp;RIN|rdf:Description/rdf:ID
&nbsp;&nbsp;CHAN|rdf:Description
&nbsp;&nbsp;&nbsp;&nbsp;DATE|rdf:Description/dc:modified
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;TIME|(covered in `DATE` mapping above)
&nbsp;&nbsp;&lt;NOTE_STRUCTURE>|(see NOTE_STRUCTURE)

#### SUBMITTER_RECORD ####

Legacy GEDCOM|GEDCOM X
-------------|--------
SUBM|rdf:Description[type=foaf:Agent]
&nbsp;&nbsp;NAME|rdf:Description/foaf:name
&nbsp;&nbsp;ADDR|rdf:Description/vcard:addr[rdf:resource->rdf:Description]
&nbsp;&nbsp;&lt;MULTIMEDIA_LINK>|(see MULTIMEDIA_LINK)
&nbsp;&nbsp;LANG|rdf:Description/xml:lang
&nbsp;&nbsp;RFN|rdf:Description/dc:identifier
&nbsp;&nbsp;&nbsp;&nbsp;TYPE|rdf:Description/dc:identifier/gx:type
&nbsp;&nbsp;RIN|rdf:Description/rdf:ID
&nbsp;&nbsp;CHAN|rdf:Description
&nbsp;&nbsp;&nbsp;&nbsp;DATE|rdf:Description/dc:modified
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;TIME|(covered in `DATE` mapping above)
&nbsp;&nbsp;&lt;NOTE_STRUCTURE>|(see NOTE_STRUCTURE)

### Substructures ###

#### ADDRESS_STRUCTURE ####

Legacy GEDCOM|GEDCOM X
-------------|--------
ADDR|rdf:Description[type=vcard:Address]/vcard:street-address
&nbsp;&nbsp;ADR1|rdf:Description[type=vcard:Address]/vcard:street-address
&nbsp;&nbsp;ADR2|rdf:Description[type=vcard:Address]/vcard:street-address
&nbsp;&nbsp;ADR3|rdf:Description[type=vcard:Address]/vcard:street-address
&nbsp;&nbsp;CITY|rdf:Description[type=vcard:Address]/vcard:locality
&nbsp;&nbsp;STAE|rdf:Description[type=vcard:Address]/vcard:region
&nbsp;&nbsp;POST|rdf:Description[type=vcard:Address]/vcard:postal-code
&nbsp;&nbsp;CTRY|rdf:Description[type=vcard:Address]/vcard:country-name
PHON|vcard:tel OR foaf:phone
EMAIL|vcard:email OR foaf:mbox
FAX|vcard:tel[type=vcard:Fax] OR foaf:phone
WWW|rdf:about OR foaf:homepage


#### ASSOCIATION_STRUCTURE ####

Legacy GEDCOM|GEDCOM X
-------------|--------
ASSO|gxc:relationship
&nbsp;&nbsp;RELA|gxc:relationship/gx:type

#### CHANGE_DATE ####

Legacy GEDCOM|GEDCOM X
-------------|--------
CHAN|rdf:Description OR gx:Attribution
&nbsp;&nbsp;DATE|rdf:Description/dc:modified OR gx:attribution/gx:modified
&nbsp;&nbsp;&nbsp;&nbsp;TIME|(covered in `DATE` mapping above)

#### CHILD_TO_FAMILY_LINK ####

Legacy GEDCOM|GEDCOM X
-------------|--------
FAMC|gxc:relationship[type=gxc:ParentChild]
&nbsp;&nbsp;PEDI|gxc:relationship[type=gxc:ParentChild]/gxc:characteristic/gx:type
&nbsp;&nbsp;STAT|n/a todo:

#### EVENT_DETAIL ####

Legacy GEDCOM|GEDCOM X
-------------|--------
TYPE|gxc:event/gx:type
DATE|gxc:event/gxc:date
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
&nbsp;&nbsp;AGE|gxc:person/gxc:characteristic[type=gxt:Age]
WIFE|gxc:relationship/gxc:person2
&nbsp;&nbsp;AGE|gxc:person/gxc:characteristic[type=gxt:Age]
&lt;EVENT_DETAIL>|(see EVENT_DETAIL)

#### FAMILY_EVENT_STRUCTURE ####

Legacy GEDCOM|GEDCOM X
-------------|--------
ANUL|gxc:relationship[type=gxt:Annulment]
CENS|gxc:relationship[type=gxt:Census]
DIV|gxc:relationship[type=gxt:Divorce]
DIVF|gxc:relationship[type=gxt:DivorceFiling]
ENGA|gxc:relationship[type=gxt:Engagement]
MARB|gxc:relationship[type=gxt:MarriageBanns]
MARC|gxc:relationship[type=gxt:MarriageContract]
MARR|gxc:relationship[type=gxt:Marriage]
MARL|gxc:relationship[type=gxt:MarriageLicense]
RESI|gxc:relationship[type=gxt:Residence]

#### INDIVIDUAL_ATTRIBUTE_STRUCTURE ####

Legacy GEDCOM|GEDCOM X
-------------|--------
CAST|gxc:characteristic[type=gxt:CasteName]/gxc:value
DSCR|gxc:characteristic[type=gxt:PhysicalDescription]/gxc:value
EDUC|gxc:characteristic[type=gxt:ScholasticAchievement]/gxc:value
IDNO|gxc:characteristic[type=gxt:NationalId]/gxc:value
NATI|gxc:characteristic[type=gxt:NationalOrigin]/gxc:value
NCHI|gxc:characteristic[type=gxt:CountOfChildren]/gxc:value
NMR|gxc:characteristic[type=gxt:CountOfMarriages]/gxc:value
OCCU|gxc:characteristic[type=gxt:Occupation]/gxc:value
PROP|gxc:characteristic[type=gxt:Possessions]/gxc:value
RELI|gxc:characteristic[type=gxt:ReligiousAffiliation]/gxc:value
RESI|gxc:characteristic[type=gxt:Dwelling]/gxc:value
SSN|gxc:characteristic[type=gxt:SocialSecurityNumber]/gxc:value
TITL|gxc:characteristic[type=gxt:TitleOfNobility]/gxc:value
FACT|gxc:characteristic[type=custom]/gxc:value

#### INDIVIDUAL_EVENT_DETAIL ####

Legacy GEDCOM|GEDCOM X
-------------|--------
&lt;EVENT_DETAIL>|(see EVENT_DETAIL)
&nbsp;&nbsp;AGE|gxc:characteristic[type=gxt:Age]/gxc:value


#### INDIVIDUAL_EVENT_STRUCTURE ####

Legacy GEDCOM|GEDCOM X
-------------|--------
BIRT|gxc:event[type=gxt:Birth]/gxc:value
CHR|gxc:event[type=gxt:Christening]/gxc:value
DEAT|gxc:event[type=gxt:Death]/gxc:value
BURI|gxc:event[type=gxt:Burial]/gxc:value
CREM|gxc:event[type=gxt:CasteName]/gxc:value
ADOP|gxc:relationship/gxc:characteristic[type=gxt:Adopted]
BAPM|gxc:event[type=gxt:Baptism]/gxc:value
BARM|gxc:event[type=gxt:BarMitzvah]/gxc:value
BASM|gxc:event[type=gxt:BasMitzvah]/gxc:value
BLES|gxc:event[type=gxt:Blessing]/gxc:value
CHRA|gxc:event[type=gxt:Christening]/gxc:value
CONF|gxc:event[type=gxt:Confirmation]/gxc:value
FCOM|gxc:event[type=gxt:FirstCommunion]/gxc:value
ORDN|gxc:event[type=gxt:Ordination]/gxc:value
NATU|gxc:event[type=gxt:Naturalization]/gxc:value
EMIG|gxc:event[type=gxt:Emigration]/gxc:value
IMMI|gxc:event[type=gxt:Immigration]/gxc:value
CENS|gxc:event[type=gxt:Census]/gxc:value
PROB|gxc:event[type=gxt:Probate]/gxc:value
WILL|gxc:event[type=gxt:Will]/gxc:value
GRAD|gxc:event[type=gxt:Graduation]/gxc:value
RETI|gxc:event[type=gxt:Retirement]/gxc:value
EVEN|gxc:event[type=custom]/gxc:value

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
NOTE|todo:

#### PERSONAL_NAME_PIECES ####

Legacy GEDCOM|GEDCOM X
-------------|--------
NPFX|gxc:part[type=gxt:Prefix]/gxc:text
GIVN|gxc:part[type=gxt:Given]/gxc:text
NICK|gxc:name[type=gxt:Nickname]/gxc:primaryForm/gxc:fullText
SPFX|n/a todo:
SURN|gxc:part[type=gxt:Surname]/gxc:text
NSFX|gxc:part[type=gxt:Suffix]/gxc:text

#### PERSONAL_NAME_STRUCTURE ####

Legacy GEDCOM|GEDCOM X
-------------|--------
NAME|gxc:name/gxc:primaryForm/gxc:fullText
&nbsp;&nbsp;TYPE|gxc:name/gx:type
&nbsp;&nbsp;NPFX|gxc:name/gxc:primaryForm/gxc:part[type=gxt:Prefix]/gxc:text
&nbsp;&nbsp;GIVN|gxc:name/gxc:primaryForm/gxc:part[type=gxt:Given]/gxc:text
&nbsp;&nbsp;NICK|gxc:name[type=gxt:Nickname]/gxc:primaryForm/gxc:fullText
&nbsp;&nbsp;SPFX|n/a todo:
&nbsp;&nbsp;SURN|gxc:name/gxc:primaryForm/gxc:part[type=gxt:Surname]/gxc:text
&nbsp;&nbsp;NSFX|gxc:name/gxc:primaryForm/gxc:part[type=gxt:Suffix]/gxc:text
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
