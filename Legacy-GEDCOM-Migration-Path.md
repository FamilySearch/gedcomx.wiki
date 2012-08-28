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

GEDCOM X uses URIs to identify and reference resources using the `id` attribute and the `resource` attribute respectively. For
more information, see the [[Developers Guide]].

Lineage-Linked Data
-------------------

The migration path is defined by using a table to map from legacy GEDCOM structures to GEDCOM X structures. Since
GEDCOM X structures are identified by a name within a specific namespace, it's necessary to supply the namespace in
the mapping table. To be concise, the namespace is shortened to `prefix:` where `prefix` represents the namespace
as follows:

Prefix|Namespace
------|---------
`gx`|`http://gedcomx.org/v1/`

The references to GEDCOM X structures are specified using an XPath-like syntax. Where "resource->" is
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
&nbsp;&nbsp;RESN|n/a
&nbsp;&nbsp;&lt;FAMILY_EVENT_STRUCTURE>|(see FAMILY_EVENT_STRUCTURE)
&nbsp;&nbsp;HUSB|gx:relationship[type=gx:Couple]/gx:person1
&nbsp;&nbsp;WIFE|gx:relationship[type=gx:Couple]/gx:person2
&nbsp;&nbsp;CHIL|gx:relationship[type=gx:ParentChild]/gx:person2
&nbsp;&nbsp;NCHI|gx:relationship[type=gx:Couple]/gx:fact[type=gx:NumberOfChildren]/gx:original
&nbsp;&nbsp;SUBM|gx:relationship/gx:attribution/gx:contributor[gx:resource->gx:Agent]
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
INDI| gx:person
&nbsp;&nbsp;RESN|n/a
&nbsp;&nbsp;NAME|gx:person/gx:name/gx:primaryForm/gx:fullText
&nbsp;&nbsp;&nbsp;&nbsp;TYPE|gx:person/gx:name/gx:type
&nbsp;&nbsp;&nbsp;&nbsp;NPFX|gx:person/gx:name/gx:primaryForm/gx:part[type=gx:Prefix]/gx:text
&nbsp;&nbsp;&nbsp;&nbsp;GIVN|gx:person/gx:name/gx:primaryForm/gx:part[type=gx:Given]/gx:text
&nbsp;&nbsp;&nbsp;&nbsp;NICK|gx:person/gx:name[type=gx:Nickname]/gx:primaryForm/gx:fullText
&nbsp;&nbsp;&nbsp;&nbsp;SPFX|n/a todo:
&nbsp;&nbsp;&nbsp;&nbsp;SURN|gx:person/gx:name/gx:primaryForm/gx:part[type=gx:Surname]/gx:text
&nbsp;&nbsp;&nbsp;&nbsp;NSFX|gx:person/gx:name/gx:primaryForm/gx:part[type=gx:Suffix]/gx:text
&nbsp;&nbsp;&nbsp;&nbsp;FONE|gx:person/gx:name/gx:alternateForm
&nbsp;&nbsp;&nbsp;&nbsp;ROMN|gx:person/gx:name/gx:alternateForm
&nbsp;&nbsp;&nbsp;&nbsp;&lt;NOTE_STRUCTURE>|(see NOTE_STRUCTURE)
&nbsp;&nbsp;&nbsp;&nbsp;&lt;SOURCE_CITATION>|(see SOURCE_CITATION)
&nbsp;&nbsp;SEX|gx:person/gx:gender
&nbsp;&nbsp;&lt;INDIVIDUAL_EVENT_STRUCTURE>| (see INDIVIDUAL_EVENT_STRUCTURE)
&nbsp;&nbsp;&lt;INDIVIDUAL_ATTRIBUTE_STRUCTURE>| (see INDIVIDUAL_ATTRIBUTE_STRUCTURE)
&nbsp;&nbsp;&lt;LDS_INDIVIDUAL_ORDINANCE>| n/a (LDS ordinances are not expressed by the GEDCOM X model, but are expressed by a proprietary model defined by FamilySearch.)
&nbsp;&nbsp;&lt;CHILD_TO_FAMILY_LINK>|gx:relationship[type=gx:ParentChild]/gx:person2
&nbsp;&nbsp;&lt;SPOUSE_TO_FAMILY_LINK>|gx:relationship[type=gx:Couple]/gx:person2
&nbsp;&nbsp;&lt;ASSOCIATION_STRUCTURE>|gx:relationship[type=custom]/gx:person1
&nbsp;&nbsp;ALIA|n/a
&nbsp;&nbsp;ANCI|n/a
&nbsp;&nbsp;DESI|n/a
&nbsp;&nbsp;RFN|gx:person/gx:alternateId
&nbsp;&nbsp;&nbsp;&nbsp;TYPE|gx:person/gx:alternateId/gx:type
&nbsp;&nbsp;RIN|gx:person/gx:id
&nbsp;&nbsp;CHAN|gx:relationship/gx:attribution
&nbsp;&nbsp;&nbsp;&nbsp;DATE|gx:relationship/gx:attribution/gx:modified
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;TIME|(covered in `DATE` mapping above)
&nbsp;&nbsp;&lt;NOTE_STRUCTURE>|(see NOTE_STRUCTURE)
&nbsp;&nbsp;&lt;SOURCE_CITATION>|(see SOURCE_CITATION)
&nbsp;&nbsp;&lt;MULTIMEDIA_LINK>|(see MULTIMEDIA_LINK)

#### MULTIMEDIA_RECORD ####

Legacy GEDCOM|GEDCOM X
-------------|--------
OBJE|gx:sourceDescription
&nbsp;&nbsp;FILE|gx:sourceDescription/gx:about
&nbsp;&nbsp;&nbsp;&nbsp;FORM|gx:sourceDescription/gx:format
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;TYPE|gx:sourceDescription/gx:type
&nbsp;&nbsp;&nbsp;&nbsp;TITL|gx:sourceDescription/gx:displayName
&nbsp;&nbsp;&nbsp;&nbsp;REFN|n/a
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;TYPE|n/a
&nbsp;&nbsp;&nbsp;&nbsp;RIN|gx:sourceDescription/gx:id
&nbsp;&nbsp;CHAN|gx:sourceDescription
&nbsp;&nbsp;&nbsp;&nbsp;DATE|gx:sourceDescription/gx:modified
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
REPO|gx:agent
&nbsp;&nbsp;NAME|gx:agent/gx:name
&nbsp;&nbsp;ADDR|gx:agent/gx:address
&nbsp;&nbsp;PHON|gx:agent/gx:phone
&nbsp;&nbsp;EMAIL|gx:agent/gx:email
&nbsp;&nbsp;FAX|gx:agent/gx:phone
&nbsp;&nbsp;WWW|gx:agent/gx:homepage
&nbsp;&nbsp;&lt;NOTE_STRUCTURE>|(see NOTE_STRUCTURE)
&nbsp;&nbsp;REFN|n/a
&nbsp;&nbsp;RIN|n/a
&nbsp;&nbsp;CHAN|per-entry attribute: X-DC-modified (see the [GEDCOM X file format specification](https://github.com/FamilySearch/gedcomx/blob/master/specifications/file-format-specification.md))

#### SOURCE_RECORD ####

Legacy GEDCOM|GEDCOM X
-------------|--------
SOUR|gx:sourceDescription
&nbsp;&nbsp;DATA|gx:sourceDescription/gx:citation
&nbsp;&nbsp;&nbsp;&nbsp;EVEN|gx:sourceDescription/gx:citation/gx:field
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;DATE|gx:sourceDescription/gx:citation/gx:field
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;PLAC|gx:sourceDescription/gx:citation/gx:field
&nbsp;&nbsp;&nbsp;&nbsp;AGNC|gx:sourceDescription/gx:citation/gx:field
&nbsp;&nbsp;&nbsp;&nbsp;&lt;NOTE_STRUCTURE>|(see NOTE_STRUCTURE)
&nbsp;&nbsp;AUTH|gx:sourceDescription/gx:citation/gx:field
&nbsp;&nbsp;TITL|gx:sourceDescription/gx:citation/gx:field
&nbsp;&nbsp;ABBR|gx:sourceDescription/gx:citation/gx:field
&nbsp;&nbsp;PUBL|gx:sourceDescription/gx:citation/gx:field
&nbsp;&nbsp;TEXT|todo
&nbsp;&nbsp;REPO|gx:sourceDescription/gx:componentOf
&nbsp;&nbsp;&nbsp;&nbsp;&lt;NOTE_STRUCTURE>|gx:sourceDescription/gx:note
&nbsp;&nbsp;&nbsp;&nbsp;CALN|gx:sourceDescription/gx:citation/gx:field
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;MEDI|gx:sourceDescription/gx:citation/gx:field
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
SUBM|gx:agent
&nbsp;&nbsp;NAME|gx:agent/gx:name
&nbsp;&nbsp;ADDR|gx:agent/gx:address
&nbsp;&nbsp;PHON|gx:agent/gx:phone
&nbsp;&nbsp;EMAIL|gx:agent/gx:mbox
&nbsp;&nbsp;FAX|gx:agent/gx:phone
&nbsp;&nbsp;WWW|gx:agent/gx:homepage
&nbsp;&nbsp;&lt;MULTIMEDIA_LINK>|(see MULTIMEDIA_LINK)
&nbsp;&nbsp;LANG|gx:agent/gx:language
&nbsp;&nbsp;RFN|n/a
&nbsp;&nbsp;RIN|n/a
&nbsp;&nbsp;&lt;NOTE_STRUCTURE>|(see NOTE_STRUCTURE)
&nbsp;&nbsp;CHAN|per-entry attribute: X-DC-modified (see the [GEDCOM X file format specification](https://github.com/FamilySearch/gedcomx/blob/master/specifications/file-format-specification.md))

### Substructures ###

#### ADDRESS_STRUCTURE ####

Legacy GEDCOM|GEDCOM X
-------------|--------
ADDR|gx:sourceDescription/gx:street
&nbsp;&nbsp;ADR1|gx:sourceDescription/gx:street2
&nbsp;&nbsp;ADR2|gx:sourceDescription/gx:street3
&nbsp;&nbsp;ADR3|gx:sourceDescription/gx:street3
&nbsp;&nbsp;CITY|gx:sourceDescription/gx:city
&nbsp;&nbsp;STAE|gx:sourceDescription/gx:stateOrProvince
&nbsp;&nbsp;POST|gx:sourceDescription/gx:postalCode
&nbsp;&nbsp;CTRY|gx:sourceDescription/gx:country
PHON|gx:sourceDescription/gx:phone
EMAIL|gx:sourceDescription/gx:email
FAX|gx:sourceDescription/gx:phone
WWW|gx:sourceDescription/gx:homepage

#### ASSOCIATION_STRUCTURE ####

Legacy GEDCOM|GEDCOM X
-------------|--------
ASSO|gx:relationship
&nbsp;&nbsp;RELA|gx:relationship/gx:type

#### CHANGE_DATE ####

Legacy GEDCOM|GEDCOM X
-------------|--------
CHAN|becomes per-entry attribute for the containing entity: X-DC-modified (see the [GEDCOM X file format specification](https://github.com/FamilySearch/gedcomx/blob/master/specifications/file-format-specification.md))

#### CHILD_TO_FAMILY_LINK ####

Legacy GEDCOM|GEDCOM X
-------------|--------
FAMC|gx:relationship[type=gx:ParentChild]
&nbsp;&nbsp;PEDI|gx:relationship[type=gx:ParentChild]/gx:fact/gx:type
&nbsp;&nbsp;STAT|n/a todo:

#### EVENT_DETAIL ####

Legacy GEDCOM|GEDCOM X
-------------|--------
TYPE|gx:fact/gx:type
DATE|gx:fact/gx:date
&lt;PLACE_STRUCTURE>|(see PLACE_STRUCTURE)
&lt;ADDRESS_STRUCTURE>|n/a todo:
AGNC|gx:sourceDescription/gx:publisher
RELI|n/a todo:
CAUS|n/a todo:
RESN|n/a
&nbsp;&nbsp;&lt;NOTE_STRUCTURE>|(see NOTE_STRUCTURE)
&nbsp;&nbsp;&lt;SOURCE_CITATION>|(see SOURCE_CITATION)
&nbsp;&nbsp;&lt;MULTIMEDIA_LINK>|(see MULTIMEDIA_LINK)

#### FAMILY_EVENT_DETAIL ####

Legacy GEDCOM|GEDCOM X
-------------|--------
HUSB|gx:relationship/gx:person1
&nbsp;&nbsp;AGE|gx:person/gx:fact[type=gx:Age]
WIFE|gx:relationship/gx:person2
&nbsp;&nbsp;AGE|gx:person/gx:fact[type=gx:Age]
&lt;EVENT_DETAIL>|(see EVENT_DETAIL)

#### FAMILY_EVENT_STRUCTURE ####

Legacy GEDCOM|GEDCOM X
-------------|--------
ANUL|gx:relationship[type=gx:Couple]/gx:fact[type=gx:Annulment]
CENS|gx:relationship[type=gx:Couple]/gx:fact[type=gx:Census]
DIV|gx:relationship[type=gx:Couple]/gx:fact[type=gx:Divorce]
DIVF|gx:relationship[type=gx:Couple]/gx:fact[type=gx:DivorceFiling]
ENGA|gx:relationship[type=gx:Couple]/gx:fact[type=gx:Engagement]
MARB|gx:relationship[type=gx:Couple]/gx:fact[type=gx:MarriageBanns]
MARC|gx:relationship[type=gx:Couple]/gx:fact[type=gx:MarriageContract]
MARR|gx:relationship[type=gx:Couple]/gx:fact[type=gx:Marriage]
MARL|gx:relationship[type=gx:Couple]/gx:fact[type=gx:MarriageLicense]
RESI|gx:relationship[type=gx:Couple]/gx:fact[type=gx:Residence]

#### INDIVIDUAL_ATTRIBUTE_STRUCTURE ####

Legacy GEDCOM|GEDCOM X
-------------|--------
CAST|gx:fact[type=gx:CasteName]/gx:original
DSCR|gx:fact[type=gx:PhysicalDescription]/gx:original
EDUC|gx:fact[type=gx:Education]/gx:original
IDNO|gx:fact[type=gx:NationalId]/gx:original
NATI|gx:fact[type=gx:Nationality]/gx:original
NCHI|gx:fact[type=gx:CountOfChildren]/gx:original
NMR|gx:fact[type=gx:CountOfMarriages]/gx:original
OCCU|gx:fact[type=gx:Occupation]/gx:original
PROP|gx:fact[type=gx:Property]/gx:original
RELI|gx:fact[type=gx:Religion]/gx:original
RESI|gx:fact[type=gx:Residence]/gx:original
SSN|gx:fact[type=gx:SocialSecurityNumber]/gx:original
TITL|gx:fact[type=gx:TitleOfNobility]/gx:original
FACT|gx:fact[type=custom]/gx:original

#### INDIVIDUAL_EVENT_DETAIL ####

Legacy GEDCOM|GEDCOM X
-------------|--------
&lt;EVENT_DETAIL>|(see EVENT_DETAIL)
&nbsp;&nbsp;AGE|n/a todo:


#### INDIVIDUAL_EVENT_STRUCTURE ####

Legacy GEDCOM|GEDCOM X
-------------|--------
BIRT|gx:fact[type=gx:Birth]/gx:original
CHR|gx:fact[type=gx:Christening]/gx:original
DEAT|gx:fact[type=gx:Death]/gx:original
BURI|gx:fact[type=gx:Burial]/gx:original
CREM|gx:fact[type=gx:CasteName]/gx:original
ADOP|gx:relationship/gx:fact[type=gx:Adopted]
BAPM|gx:fact[type=gx:Baptism]/gx:original
BARM|gx:fact[type=gx:BarMitzvah]/gx:original
BASM|gx:fact[type=gx:BatMitzvah]/gx:original
BLES|gx:fact[type=gx:Blessing]/gx:original
CHRA|gx:fact[type=gx:AdultChristening]/gx:original
CONF|gx:fact[type=gx:Confirmation]/gx:original
FCOM|gx:fact[type=gx:FirstCommunion]/gx:original
ORDN|gx:fact[type=gx:Ordination]/gx:original
NATU|gx:fact[type=gx:Naturalization]/gx:original
EMIG|gx:fact[type=gx:Emigration]/gx:original
IMMI|gx:fact[type=gx:Immigration]/gx:original
CENS|gx:fact[type=gx:Census]/gx:original
PROB|gx:fact[type=gx:Probate]/gx:original
WILL|gx:fact[type=gx:Will]/gx:original
GRAD|gx:fact[type=gx:Education]/gx:original
RETI|gx:fact[type=gx:Retirement]/gx:original
EVEN|gx:fact[type=custom]/gx:original

#### LDS_INDIVIDUAL_ORDINANCE ####

Not applicable. LDS ordinances are not expressed by the GEDCOM X model, but are expressed by a proprietary model defined by FamilySearch.

#### LDS_SPOUSE_SEALING ####

Not applicable. LDS ordinances are not expressed by the GEDCOM X model, but are expressed by a proprietary model defined by FamilySearch.

#### MULTIMEDIA_LINK ####

Legacy GEDCOM|GEDCOM X
-------------|--------
OBJE|gx:source
&nbsp;&nbsp;FILE|gx:source/gx:resource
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
NPFX|gx:part[type=gx:Prefix]/gx:text
GIVN|gx:part[type=gx:Given]/gx:text
NICK|gx:name[type=gx:Nickname]/gx:primaryForm/gx:fullText
SPFX|n/a todo:
SURN|gx:part[type=gx:Surname]/gx:text
NSFX|gx:part[type=gx:Suffix]/gx:text

#### PERSONAL_NAME_STRUCTURE ####

Legacy GEDCOM|GEDCOM X
-------------|--------
NAME|gx:name/gx:primaryForm/gx:fullText
&nbsp;&nbsp;TYPE|gx:name/gx:type
&nbsp;&nbsp;NPFX|gx:name/gx:primaryForm/gx:part[type=gx:Prefix]/gx:text
&nbsp;&nbsp;GIVN|gx:name/gx:primaryForm/gx:part[type=gx:Given]/gx:text
&nbsp;&nbsp;NICK|gx:name[type=gx:Nickname]/gx:primaryForm/gx:fullText
&nbsp;&nbsp;SPFX|n/a todo:
&nbsp;&nbsp;SURN|gx:name/gx:primaryForm/gx:part[type=gx:Surname]/gx:text
&nbsp;&nbsp;NSFX|gx:name/gx:primaryForm/gx:part[type=gx:Suffix]/gx:text
&nbsp;&nbsp;FONE|gx:name/gx:alternateForm
&nbsp;&nbsp;ROMN|gx:name/gx:alternateForm

#### PLACE_STRUCTURE ####

Legacy GEDCOM|GEDCOM X
-------------|--------
PLAC|gx:place/gx:original
&nbsp;&nbsp;FORM|n/a
&nbsp;&nbsp;FONE|n/a
&nbsp;&nbsp;ROMN|n/a
&nbsp;&nbsp;MAP|n/a

#### SOURCE_CITATION ####

Note that GEDCOM X does not support "inline" sources, so these structures must be described using the SOURCE_RECORD mapping.

Legacy GEDCOM|GEDCOM X
-------------|--------
SOUR|gx:source/gx:resource

#### SOURCE_REPOSITORY_CITATION ####

See "REPOSITORY_RECORD".

#### SPOUSE_TO_FAMILY_LINK ####

Legacy GEDCOM|GEDCOM X
-------------|--------
FAMS|gx:relationship[type=gx:Couple]

### Primitive Elements ###

See mappings defined above as needed.
