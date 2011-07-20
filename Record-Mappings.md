Here are some common records and how their most common fields map to a [record](namespaces/gxr_record.html).

The mapping uses a [XPath](http://www.w3.org/TR/xpath/)-like syntax to denote the mapping to the data structure. Where an
index into a collection is needed, '0' is used as the example value of the index.

"Field Id" is to be considered as a suggestion. Remember that "field id" is different from the id of the data.

Birth, Baptism, or Christening Records
--------------------------------------

Field | Field Id | Mapping | Notes
------|----------|---------|------
Name | PR_NAME | `record.persona[]{principal=true}.name[]{NameType.name}.original` |
Also Known As|PR_NAME_AKA| `record.persona[]{principal=true}.name[]{NameType.also_known_as}.original` | 
Titles & Terms|PR_NAME_TITLES|I'm confused by this--In Oreo, we had "prefix" titles and "suffix" titles.  `record.persona[]{principal=true}.name[].parts[]{NamePartType.prefix/NamePartType.suffix}.original` | 
Event|EVENT_TYPE|`record.event[]{primary=true}.type` (when producing a record from a template, this is tricky and takes special processing) | 
Event Date|EVENT_DATE| `record.event[]{primary=true}.date.original` | 
Event Place|EVENT_PLACE| `record.event[]{primary=true}.place.original` | 
Residence|PR_RESIDENCE| `record.event[]{`EventType.residence`}.place.original` | 
Gender|PR_SEX_CODE| `record.persona[]{principal=true}.gender.original` | 
Age|PR_AGE_IN_YEARS| `record.persona[]{principal=true}.gender.original` | 
Race|PR_RACE_OR_COLOR| `record.persona[]{principal=true}.characteristic[]{CharacteristicType.race}.original` | 
Birth Date|PR_BIRTH_DATE| `record.event[]{EventType.birth}.date.original` (Principal role in event is handled in template e.g. `record.persona[]{principal=true}.eventRole[].event{principal=true}` If `record.type=RecordType.birth` then `event.isPrimary=true`.  This pattern follows for other events as well) | 
Birthplace|PR_BIRTH_PLACE| `record.event[]{EventType.birth}.place.original` | 
Christening Date|PR_CHR_DATE| `record.event[]{EventType.christening}.date.original`| 
Christening Place|PR_CHR_PLACE| `record.event[]{EventType.christening}.place.original`| 
Christening Age|PR_CHR_AGE_IN_YEARS| `record.persona[]{principal=true}.age.original` (assumes this is a christening record.  If not, we have a model deficiency and "age" needs to have an "at event" reference) | 
Father's Name|PR_FTHR_NAME| `record.persona[].name[]{NameType.name}.original` (relationship to principal is created in template) | 
Father's Titles & Terms|PR_FTHR_NAME_TITLES| (follow pattern in PR_NAME) | 
Father's Birthplace|PR_FTHR_BIRTH_PLACE| (follow pattern in PR_BIRTH_PLACE) | 
Father's Age|PR_FTHR_AGE_IN_YEARS| (follow pattern in PR_AGE--age is still relative to primary event of the record) | 
Father's Occupation|PR_FTHR_OCCUPATION| `record.persona[].characteristic[]{CharacteristicType.occupation}.original` | 
Mother's Name|PR_MTHR_NAME| (follow pattern in PR_NAME) | 
Mother's Titles & Terms|PR_MTHR_NAME_TITLES| (follow pattern in PR_NAME_TITLES) | 
Mother's Birthplace|PR_MTHR_BIRTH_PLACE| (follow pattern in PR_BIRTH_PLACE) | 
Mother's Age|PR_MTHR_AGE_IN_YEARS| (follow pattern in PR_AGE) | 
Paternal Grandfather's Name|PR_PGNDF_NAME| (follow pattern in PR_NAME) | 
Paternal Grandmother's Name|PR_PGNDM_NAME| (follow pattern in PR_NAME)  | 
Maternal Grandfather's Name|PR_MGNDF_NAME| (follow pattern in PR_NAME)  | 
Maternal Grandmother's Name|PR_MGNDM_NAME| (follow pattern in PR_NAME)  | 
Other Name(s)|OTHER_NAMES| `record.persona[]{principal=true}.name[]{NameType.other}.original` | 
Reference Number|REF_ID| `record.field[]{fieldId="REF_ID"}.original` | 
Volume|VOLUME_TITLE| `record.field[]{fieldId="VOLUME_TITLE"}.original`| 
Page|PAGE| `record.field[]{fieldId="PAGE"}.original` | 
Sheet Letter|SHEET_LTR| `record.field[]{fieldId="SHEET_LTR"}.original` | 
Line Number|LINE_NBR| `record.field[]{{fieldId="LINE_NBR"}.original` | 
Film Number|FILM_NUMBER| `record.field[]{{fieldId="FILM_NUMBER"}.original` | 
Digital Folder Number|DIGITAL_GS_NUMBER| `record.field[]{fieldId="DIGITAL_GS_NUMBER"}.original` | 
Image Number|IMAGE_NBR| `record.field[]{fieldId="IMAGE_NBR"}.original`| 

Death and Burial Records
------------------------

Field | Field Id | Mapping | Notes
------|----------|---------|------
Name|PR_NAME| | 
Also Known As|PR_NAME_AKA| | 
Titles & Terms|PR_NAME_TITLES| | 
Event|EVENT_TYPE| | 
Event Date|EVENT_DATE| | 
Event Place|EVENT_PLACE| | 
Residence|PR_RESIDENCE| | 
Street Address|PR_ADDRESS_STREET| `record.event[]{EventType.residence}.place.part[]{PlacePartType.address}.original` | 
Gender|PR_SEX_CODE| | 
Age|PR_AGE_IN_YEARS| | 
Marital Status|PR_MARITAL_STATUS| `record.persona[]{principal=true}.characteristic[]{CharacteristicType.marital_status}.original` | 
Previous Spouse|PR_PREV_WF_NAME| (Follow pattern in PR_NAME, set up relationship in template) | 
Nationality|PR_NATIONALITY| `record.persona[]{principal=true}.characteristic[]{CharacteristicType.national_origin}.original` | 
Ethnicity|PR_ETHNICITY| Do we need to add ethnicity to our list of characteristic types? | 
Race|PR_RACE_OR_COLOR| | 
Occupation|PR_OCCUPATION| | 
Birth Date|PR_BIRTH_DATE| | 
Birthplace|PR_BIRTH_PLACE| | 
Death Date|PR_DEATH_DATE| | 
Death Place|PR_DEATH_PLACE| | 
Death Age|PR_DEATH_AGE_IN_YEARS| same as PR_AGE_IN_YEARS | 
Estimated Birth Year|PR_ESTIMATED_BIRTH_YEAR| `record.event[]{EventType.birth}.date.part[]{DatePartType.year}.normalized` (or `interpreted`, if done by a user) | 
Burial Date|PR_BURIAL_DATE| | 
Burial Place|PR_BURIAL_PLACE| | 
Cemetery|CEMETERY_NAME| `record.event[]{EventType.burial}.place.part[]{PlacePartType.cemetery}.original` | 
Funeral Home|FUNERAL_HOME| should this be its own characteristic ala `record.persona[].characteristic[]{CharacteristicType.funeral_home}` or should it be part of the burial place ala `record.event[]{EventType.burial}.place.part[]{PlacePartType.mortuary}.original`? | 
Funeral Home Place|FUNERAL_HOME_PLACE| If FUNERAL_HOME was its own characteristic, then this could be the place i.e. `record.persona[].characteristic[]{CharacteristicType.funeral_home}.place.original` | 
Obituary|PR_OBITUARY_NOTICE| What goes in this field?--is it the full text of the obituary, or is it the citation to which newspaper it was published in and on what date? Either way, it is probably just a field on the record i.e. `record.field[]{type="PR_OBITUARY_NOTICE"}.original` | 
Father's Name|PR_FTHR_NAME| | 
Father's Titles & Terms|PR_FTHR_NAME_TITLES| | 
Father's Birthplace|PR_FTHR_BIRTH_PLACE| | 
Father's Occupation|PR_FTHR_OCCUPATION| | 
Mother's Name|PR_MTHR_NAME| | 
Mother's Titles & Terms|PR_MTHR_NAME_TITLES| | 
Additional Relatives|PR_ADDL_RELATIVES_IND| What goes in here?  This is a very strange field. | 
Spouse's Name|SPOUSE_NAME| | 
Spouse's Titles & Terms|SPOUSE_NAME_TITLES| | 
Spouse's Residence|SPOUSE_RESIDENCE| | 
Other Name(s)|OTHER_NAMES| | 
Informant's Name|INFORMANT_NAME| This is a new person on the record i.e. `record.persona[].name[].original` and the person has a role description of "informant" i.e `record.persona[].eventRole[].description="Informant"` |
Informant's Locality|INFORMANT_LOCALITY| Not sure what this is.  Is it where the informant lives?  If so, give the informant a residence event and make this the place i.e. `record.event[]{EventType.residence}.place.original` | 
Reference Number|REF_ID| | 
Volume|VOLUME_TITLE| | 
Page|PAGE| | 
Sheet Letter|SHEET_LTR| | 
Line Number|LINE_NBR| | 
Film Number|FILM_NUMBER| | 
Digital Folder Number|DIGITAL_GS_NUMBER| | 
Image Number|IMAGE_NBR| | 

Marriage Records
----------------

Field | Field Id | Mapping | Notes
------|----------|---------|------
Name|PR_NAME| | 
Also Known As|PR_NAME_AKA| | 
Titles & Terms|PR_NAME_TITLES| | 
Event|EVENT_TYPE| | 
Event Date|EVENT_DATE| | 
Event Place|EVENT_PLACE| | 
Residence|PR_RESIDENCE| | 
Street Address|PR_ADDRESS_STREET| | 
Gender|PR_SEX_CODE| | 
Age|PR_AGE_IN_YEARS| | 
Marital Status|PR_MARITAL_STATUS| | 
Previous Spouse|PR_PREV_WF_NAME| | 
Nationality|PR_NATIONALITY| | 
Ethnicity|PR_ETHNICITY| | 
Race|PR_RACE_OR_COLOR| | 
Occupation|PR_OCCUPATION| | 
Birth Date|PR_BIRTH_DATE| | 
Birthplace|PR_BIRTH_PLACE| | 
Marriage Date|MARRIAGE_DATE| | 
Marriage Place|MARRIAGE_PLACE| | 
Marriage Registration Place|MARRIAGE_REGISTRATION_PLACE| `record.event[]{EventType.marriage_registration}.place.original` | 
Marriage Type|MARRIAGE_TYPE| What kind of data is this?  Possibly just a field: `record.field[]{fieldId="MARRIAGE_TYPE"}.original` | 
Intended Marriage Date|INTENDED_MARRIAGE_DATE| ???Should we add `EventType.intended_marriage`??? `record.event[]{EventType.intended_marriage}.date.original` | 
Intended Marriage Place|INTENDED_MARRIAGE_PLACE| `record.event[]{EventType.intended_marriage}.place.original`| 
Marriage Date Note|NOTE_MARRIAGE_DATE| Is this a "marriage notice"?  If so: `record.event[]{EventType.marriage_notice}.date.original`| 
Marriage Place Note|NOTE_MARRIAGE_PLACE| `record.event[]{EventType.intended_marriage}.place.original`| 
Estimated Birth Year|PR_ESTIMATED_BIRTH_YEAR| | 
Father's Name|PR_FTHR_NAME| | 
Father's Titles & Terms|PR_FTHR_NAME_TITLES| | 
Father's Birthplace|PR_FTHR_BIRTH_PLACE| | 
Father's Occupation|PR_FTHR_OCCUPATION| | 
Mother's Name|PR_MTHR_NAME| | 
Mother's Titles & Terms|PR_MTHR_NAME_TITLES| | 
Mother's Birthplace|PR_MTHR_BIRTH_PLACE| | 
Paternal Grandfather's Name|PR_PGNDF_NAME| | 
Paternal Grandmother's Name|PR_PGNDM_NAME| | 
Maternal Grandfather's Name|PR_MGNDF_NAME| | 
Maternal Grandmother's Name|PR_MGNDM_NAME| | 
Additional Relatives|PR_ADDL_RELATIVES_IND| ??? Again, what is this ??? | 
Spouse's Name|SPOUSE_NAME| | 
Spouse's Titles & Terms|SPOUSE_NAME_TITLES| | 
Spouse's Residence|SPOUSE_RESIDENCE| | 
Spouse's Gender|SPOUSE_SEX_CODE| | 
Spouse's Age|SPOUSE_AGE_IN_YEARS| | 
Spouse's Marital Status|SPOUSE_MARITAL_STATUS| | 
Spouse's Previous Husband|SPOUSE_PREV_HS_NAME| | 
Spouse's Race |SPOUSE_RACE_OR_COLOR| | 
Spouse's Birth Date|SPOUSE_BIRTH_DATE| | 
Spouse's Birthplace|SPOUSE_BIRTH_PLACE| | 
Spouse's Estimated Birth Year|SPOUSE_ESTIMATED_BIRTH_YEAR| `record.event[]{EventType.birth}.date.part[]{DatePartType.year}.original` | 
Spouse's Father|SPOUSE_FTHR_NAME| | 
Spouse's Father's Titles & Terms |SPOUSE_FTHR_NAME_TITLES| | 
Spouse's Mother|SPOUSE_MTHR_NAME| | 
Spouse's Mother's Titles & Terms |SPOUSE_MTHR_NAME_TITLES| | 
Spouse's Paternal Grandfather|SPOUSE_PGNDF_NAME| | 
Spouse's Paternal Grandmother's Name|SPOUSE_PGNDM_NAME| | 
Spouse's Maternal Grandfather's Name|SPOUSE_MGNDF_NAME| | 
Spouse's Maternal Grandmother's Name|SPOUSE_MGNDM_NAME| | 
Other Name(s)|OTHER_NAMES| | 
Reference Number|REF_ID| | 
Volume|VOLUME_TITLE| | 
Page|PAGE| | 
Sheet Letter|SHEET_LTR| | 
Line Number|LINE_NBR| | 
Film Number|FILM_NUMBER| | 
Digital Folder Number|DIGITAL_GS_NUMBER| | 
Image Number|IMAGE_NBR| | 

Mixed Vital Records
-------------------

Field | Field Id | Mapping | Notes
------|----------|---------|------
Name|PR_NAME| | 
Also Known As|PR_NAME_AKA| | 
Titles & Terms|PR_NAME_TITLES| | 
Event|EVENT_TYPE| | 
Event Date|EVENT_DATE| | 
Event Place|EVENT_PLACE| | 
Residence|PR_RESIDENCE| | 
Street Address|PR_ADDRESS_STREET| | 
Gender|PR_SEX_CODE| | 
Age|PR_AGE_IN_YEARS| | 
Marital Status|PR_MARITAL_STATUS| | 
Previous Spouse|PR_PREV_WF_NAME| | 
Nationality|PR_NATIONALITY| | 
Ethnicity|PR_ETHNICITY| | 
Race|PR_RACE_OR_COLOR| | 
Occupation|PR_OCCUPATION| | 
Birth Date|PR_BIRTH_DATE| | 
Birthplace|PR_BIRTH_PLACE| | 
Christening Date|PR_CHR_DATE| | 
Christening Place|PR_CHR_PLACE| | 
Christening Age|PR_CHR_AGE_IN_YEARS| | 
Marriage Date|MARRIAGE_DATE| | 
Marriage Place|MARRIAGE_PLACE| | 
Marriage Registration Place|MARRIAGE_REGISTRATION_PLACE| | 
Marriage Type|MARRIAGE_TYPE| | 
Intended Marriage Date|INTENDED_MARRIAGE_DATE| | 
Intended Marriage Place|INTENDED_MARRIAGE_PLACE| | 
Marriage Date Note|NOTE_MARRIAGE_DATE| | 
Marriage Place Note|NOTE_MARRIAGE_PLACE| | 
Death Date|PR_DEATH_DATE| | 
Death Place|PR_DEATH_PLACE| | 
Death Age|PR_DEATH_AGE_IN_YEARS| | 
Estimated Birth Year|PR_ESTIMATED_BIRTH_YEAR| | 
Burial Date|PR_BURIAL_DATE| | 
Burial Place|PR_BURIAL_PLACE| | 
Cemetery|CEMETERY_NAME| | 
Funeral Home|FUNERAL_HOME| | 
Father's Name|PR_FTHR_NAME| | 
Father's Titles & Terms|PR_FTHR_NAME_TITLES| | 
Father's Birthplace|PR_FTHR_BIRTH_PLACE| | 
Father's Age|PR_FTHR_AGE_IN_YEARS| | 
Father's Occupation|PR_FTHR_OCCUPATION| | 
Mother's Name|PR_MTHR_NAME| | 
Mother's Titles & Terms|PR_MTHR_NAME_TITLES| | 
Mother's Birthplace|PR_MTHR_BIRTH_PLACE| | 
Mother's Age|PR_MTHR_AGE_IN_YEARS| | 
Paternal Grandfather's Name|PR_PGNDF_NAME| | 
Paternal Grandmother's Name|PR_PGNDM_NAME| | 
Maternal Grandfather's Name|PR_MGNDF_NAME| | 
Maternal Grandmother's Name|PR_MGNDM_NAME| | 
Additional Relatives|PR_ADDL_RELATIVES_IND| | 
Spouse's Name|SPOUSE_NAME| | 
Spouse's Titles & Terms|SPOUSE_NAME_TITLES| | 
Spouse's Residence|SPOUSE_RESIDENCE| | 
Spouse's Gender|SPOUSE_SEX_CODE| | 
Spouse's Age|SPOUSE_AGE_IN_YEARS| | 
Spouse's Marital Status|SPOUSE_MARITAL_STATUS| | 
Spouse's Previous Husband|SPOUSE_PREV_HS_NAME| | 
Spouse's Race |SPOUSE_RACE_OR_COLOR| | 
Spouse's Birth Date|SPOUSE_BIRTH_DATE| | 
Spouse's Birthplace|SPOUSE_BIRTH_PLACE| | 
Spouse's Estimated Birth Year|SPOUSE_ESTIMATED_BIRTH_YEAR| | 
Spouse's Father|SPOUSE_FTHR_NAME| | 
Spouse's Father's Titles & Terms |SPOUSE_FTHR_NAME_TITLES| | 
Spouse's Mother|SPOUSE_MTHR_NAME| | 
Spouse's Mother's Titles & Terms |SPOUSE_MTHR_NAME_TITLES| | 
Spouse's Paternal Grandfather|SPOUSE_PGNDF_NAME| | 
Spouse's Paternal Grandmother's Name|SPOUSE_PGNDM_NAME| | 
Spouse's Maternal Grandfather's Name|SPOUSE_MGNDF_NAME| | 
Spouse's Maternal Grandmother's Name|SPOUSE_MGNDM_NAME| | 
Other Name(s)|OTHER_NAMES| | 
Reference Number|REF_ID| | 
Volume|VOLUME_TITLE| | 
Page|PAGE| | 
Sheet Letter|SHEET_LTR| | 
Line Number|LINE_NBR| | 
Film Number|FILM_NUMBER| | 
Digital Folder Number|DIGITAL_GS_NUMBER| | 
Image Number|IMAGE_NBR| | 

Census Records
--------------

Field | Field Id | Mapping | Notes
------|----------|---------|------
Name|PR_NAME| | 
Also Known As|PR_NAME_AKA| | 
Titles & Terms|PR_NAME_TITLES| | 
Event|EVENT_TYPE| | 
Event Date|EVENT_DATE| | 
Event Place|EVENT_PLACE| | 
Residence|PR_RESIDENCE| | 
Street Address|PR_ADDRESS_STREET| | 
Gender|PR_SEX_CODE| | 
Age|PR_AGE_IN_YEARS| | 
Marital Status|PR_MARITAL_STATUS| | 
Nationality|PR_NATIONALITY| | 
Ethnicity|PR_ETHNICITY| | 
Race|PR_RACE_OR_COLOR| | 
Alien or Citizen|PR_CITIZEN_US_IND| Add a new QName and make it a characteristic?  `record.persona[].characteristic[]{CharacteristicType.citizen}.original`| 
Foreign Born|PR_NATIVITY_OTHER_COUNTRIES| `record.field[]{fieldId="PR_NATIVITY_OTHER_COUNTRIES"}.original`| 
Occupation|PR_OCCUPATION| | 
Relationship to Head of Household|PR_RELATIONSHIP_TO_HEAD| | 
Religion|PR_RELIGION| `record.persona[]{principal=true}.characteristic[]{CharacteristicType.religious_affiliation}.original`| 
Military Regiment|PR_REGIMENT| persona characteristic.  Need new characteristic type? | 
Military Rank|PR_RANK| persona characteristic.  Need new characteristic type? | 
Company or Battery|PR_COMPANY| persona characteristic.  Need new characteristic type? | 
Arrival Year|PR_ARRIVAL_YEAR| `record.event[]{EventType.immigration}.date.part[]{DatePartType.year}.original`| 
Military Service Location|PR_MILITARY_SERVICE_LOCATION| `record.event[]{EventType.military_service}.place.original`| 
Father's Name|PR_FTHR_NAME| | 
Father's Titles & Terms|PR_FTHR_NAME_TITLES| | 
Father's Birthplace|PR_FTHR_BIRTH_PLACE| | 
Father's Age|PR_FTHR_AGE_IN_YEARS| | 
Father's Occupation|PR_FTHR_OCCUPATION| | 
Mother's Name|PR_MTHR_NAME| | 
Mother's Titles & Terms|PR_MTHR_NAME_TITLES| | 
Mother's Birthplace|PR_MTHR_BIRTH_PLACE| | 
Mother's Age|PR_MTHR_AGE_IN_YEARS| | 
Paternal Grandfather's Name|PR_PGNDF_NAME| | 
Paternal Grandmother's Name|PR_PGNDM_NAME| | 
Maternal Grandfather's Name|PR_MGNDF_NAME| | 
Maternal Grandmother's Name|PR_MGNDM_NAME| | 
Additional Relatives|PR_ADDL_RELATIVES_IND| | 
Spouse's Name|SPOUSE_NAME| | 
Spouse's Titles & Terms|SPOUSE_NAME_TITLES| | 
Spouse's Residence|SPOUSE_RESIDENCE| | 
Spouse's Gender|SPOUSE_SEX_CODE| | 
Spouse's Age|SPOUSE_AGE_IN_YEARS| | 
Spouse's Marital Status|SPOUSE_MARITAL_STATUS| | 
Spouse's Race |SPOUSE_RACE_OR_COLOR| | 
Spouse's Birth Date|SPOUSE_BIRTH_DATE| | 
Spouse's Birthplace|SPOUSE_BIRTH_PLACE| | 
Spouse's Estimated Birth Year|SPOUSE_ESTIMATED_BIRTH_YEAR| | 
Spouse's Father|SPOUSE_FTHR_NAME| | 
Spouse's Father's Titles & Terms |SPOUSE_FTHR_NAME_TITLES| | 
Spouse's Mother|SPOUSE_MTHR_NAME| | 
Spouse's Mother's Titles & Terms |SPOUSE_MTHR_NAME_TITLES| | 
Spouse's Paternal Grandfather|SPOUSE_PGNDF_NAME| | 
Spouse's Paternal Grandmother's Name|SPOUSE_PGNDM_NAME| | 
Spouse's Maternal Grandfather's Name|SPOUSE_MGNDF_NAME| | 
Spouse's Maternal Grandmother's Name|SPOUSE_MGNDM_NAME| | 
Other Name(s)|OTHER_NAMES| | 
File Name|FILE_NAME| field | 
Court|COURT_NAME| field | 
Court Folder Name|FOLDER_LABEL| field | 
Clerk's Locality|CLERKS_LOCALITY| | 
Estimated Precinct Locality|EVENT_PRECINCT_LOCALITY_EST| | 
Enumeration Place|EVENT_ENUMERATION_PLACE| | 
Family Number|HOUSEHOLD_ID| `record.field[]{type=FieldType.household_id, fieldId="HOUSEHOLD_ID"}.original`| 
Document Number|DOCUMENT_NUMBER| field | 
Reference Number|REF_ID| field | 
Volume|VOLUME_TITLE| field | 
Page|PAGE| field | 
Sheet Letter|SHEET_LTR| field | 
Line Number|LINE_NBR| field | 
Film Number|FILM_NUMBER| field | 
Digital Folder Number|DIGITAL_GS_NUMBER| field | 
Image Number|IMAGE_NBR| field | 
First Image Number|IMAGE_START| What kind of data goes in here? | 
Last Image Number|IMAGE_END| What kind of data goes in here? | 
Number of Images|NUMBER_OF_IMAGES| field | 

Probate Records
---------------

Field | Field Id | Mapping | Notes
------|----------|---------|------
Name|PR_NAME| | 
Also Known As|PR_NAME_AKA| | 
Titles & Terms|PR_NAME_TITLES| | 
Event|EVENT_TYPE| | 
Event Date|EVENT_DATE| | 
Event Place|EVENT_PLACE| | 
Gender|PR_SEX_CODE| | 
Age|PR_AGE_IN_YEARS| | 
Marital Status|PR_MARITAL_STATUS| | 
Occupation|PR_OCCUPATION| | 
Military Regiment|PR_REGIMENT| | 
Military Service Branch|PR_MILITARY_UNIT| | 
Military Rank|PR_RANK| | 
Intended Marriage Place|INTENDED_MARRIAGE_PLACE| | 
Death Date|PR_DEATH_DATE| | 
Death Place|PR_DEATH_PLACE| | 
Death Age|PR_DEATH_AGE_IN_YEARS| | 
Estimated Birth Year|PR_ESTIMATED_BIRTH_YEAR| | 
Burial Date|PR_BURIAL_DATE| | 
Burial Place|PR_BURIAL_PLACE| | 
Cemetery|CEMETERY_NAME| | 
Funeral Home|FUNERAL_HOME| | 
Father's Name|PR_FTHR_NAME| | 
Father's Titles & Terms|PR_FTHR_NAME_TITLES| | 
Father's Birthplace|PR_FTHR_BIRTH_PLACE| | 
Father's Age|PR_FTHR_AGE_IN_YEARS| | 
Father's Occupation|PR_FTHR_OCCUPATION| | 
Mother's Name|PR_MTHR_NAME| | 
Mother's Titles & Terms|PR_MTHR_NAME_TITLES| | 
Mother's Birthplace|PR_MTHR_BIRTH_PLACE| | 
Mother's Age|PR_MTHR_AGE_IN_YEARS| | 
Paternal Grandfather's Name|PR_PGNDF_NAME| | 
Paternal Grandmother's Name|PR_PGNDM_NAME| | 
Maternal Grandfather's Name|PR_MGNDF_NAME| | 
Maternal Grandmother's Name|PR_MGNDM_NAME| | 
Additional Relatives|PR_ADDL_RELATIVES_IND| | 
Spouse's Name|SPOUSE_NAME| | 
Spouse's Titles & Terms|SPOUSE_NAME_TITLES| | 
Spouse's Residence|SPOUSE_RESIDENCE| | 
Spouse's Gender|SPOUSE_SEX_CODE| | 
Spouse's Age|SPOUSE_AGE_IN_YEARS| | 
Spouse's Marital Status|SPOUSE_MARITAL_STATUS| | 
Spouse's Previous Husband|SPOUSE_PREV_HS_NAME| | 
Spouse's Race |SPOUSE_RACE_OR_COLOR| | 
Spouse's Birth Date|SPOUSE_BIRTH_DATE| | 
Spouse's Birthplace|SPOUSE_BIRTH_PLACE| | 
Spouse's Estimated Birth Year|SPOUSE_ESTIMATED_BIRTH_YEAR| | 
Spouse's Father|SPOUSE_FTHR_NAME| | 
Spouse's Father's Titles & Terms |SPOUSE_FTHR_NAME_TITLES| | 
Spouse's Mother|SPOUSE_MTHR_NAME| | 
Spouse's Mother's Titles & Terms |SPOUSE_MTHR_NAME_TITLES| | 
Spouse's Paternal Grandfather|SPOUSE_PGNDF_NAME| | 
Spouse's Paternal Grandmother's Name|SPOUSE_PGNDM_NAME| | 
Spouse's Maternal Grandfather's Name|SPOUSE_MGNDF_NAME| | 
Spouse's Maternal Grandmother's Name|SPOUSE_MGNDM_NAME| | 
Other Name(s)|OTHER_NAMES| | 
Probate Place|PROBATE_PLACE| | 
Probate Estate Place|PROBATE_ESTATE_PLACE| | 
Estate Type|ESTATE_TYPE| | 
File Name|FILE_NAME| | 
Court|COURT_NAME| | 
Court Folder Name|FOLDER_LABEL| | 
Clerk's Locality|CLERKS_LOCALITY| | 
Estimated Precinct Locality|EVENT_PRECINCT_LOCALITY_EST| | 
Enumeration Place|EVENT_ENUMERATION_PLACE| | 
Document Number|DOCUMENT_NUMBER| | 
Reference Number|REF_ID| | 
Volume|VOLUME_TITLE| | 
Page|PAGE| | 
Sheet Letter|SHEET_LTR| | 
Line Number|LINE_NBR| | 
Film Number|FILM_NUMBER| | 
Digital Folder Number|DIGITAL_GS_NUMBER| | 
Image Number|IMAGE_NBR| | 
First Image Number|IMAGE_START| | 
Last Image Number|IMAGE_END| | 
Number of Images|NUMBER_OF_IMAGES| | 

Pension Records
---------------

Field | Field Id | Mapping | Notes
------|----------|---------|------
Name|PR_NAME| | 
Titles & Terms|PR_NAME_TITLES| | 
Event|EVENT_TYPE| | 
Event Date|EVENT_DATE| | 
Age|PR_AGE_IN_YEARS| | 
Military Regiment|PR_REGIMENT| | 
Military Service Branch|PR_MILITARY_UNIT| | 
Company or Battery|PR_COMPANY| | 
Military Service Location|PR_MILITARY_SERVICE_LOCATION| | 
Death Date|PR_DEATH_DATE| | 
Death Place|PR_DEATH_PLACE| | 
Other Name(s)|OTHER_NAMES| | 
Reference Number|REF_ID| | 
Volume|VOLUME_TITLE| | 
Page|PAGE| | 
NARA Publication Title|NARA_PUBLICATION_TITLE| The fields here and below could be used to create a proper bibliographic citation for the record.  We ought to consider this. | 
NARA Publication Number|NARA_PUBLICATION_NUMBER| | 
NARA Roll Number|NARA_ROLL_NUMBER| | 
Film Number|FILM_NUMBER| | 
Digital Folder Number|DIGITAL_GS_NUMBER| | 
Image Number|IMAGE_NBR| | 

Military Records
----------------

Field | Field Id | Mapping | Notes
------|----------|---------|------
Name|PR_NAME| | 
Titles & Terms|PR_NAME_TITLES| | 
Event|EVENT_TYPE| | 
Event Date|EVENT_DATE| | 
Event Place|EVENT_PLACE| | 
Age|PR_AGE_IN_YEARS| | 
Military Regiment|PR_REGIMENT| | 
Military Service Branch|PR_MILITARY_UNIT| | 
Company or Battery|PR_COMPANY| | 
Military Service Location|PR_MILITARY_SERVICE_LOCATION| | 
Estimated Birth Year|PR_ESTIMATED_BIRTH_YEAR| | 
Other Name(s)|OTHER_NAMES| | 
Reference Number|REF_ID| | 
Volume|VOLUME_TITLE| | 
Page|PAGE| | 
NARA Publication Title|NARA_PUBLICATION_TITLE| | 
NARA Publication Number|NARA_PUBLICATION_NUMBER| | 
NARA Roll Number|NARA_ROLL_NUMBER| | 
Film Number|FILM_NUMBER| | 
Digital Folder Number|DIGITAL_GS_NUMBER| | 
Image Number|IMAGE_NBR| | 
