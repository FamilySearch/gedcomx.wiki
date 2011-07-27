Here are some common records and how their most common fields map to a [record](namespaces/gxr_record.html).

The mapping uses a [XPath](http://www.w3.org/TR/xpath/)-like syntax to denote the mapping to the data structure.

"Field Id" is to be considered as a suggestion. Remember that "field id" is different from the id of the data.

Birth, Baptism, or Christening Records
--------------------------------------

Field | Field Id | Mapping | Notes
------|----------|---------|------
Name | PR_NAME | `record.persona[principal=true].name[type=name].original` |
Also Known As|PR_NAME_AKA| `record.persona[principal=true].name[type=also_known_as].original` |
Titles & Terms|PR_NAME_TITLES|`record.persona[principal=true].name[].parts[type=prefix OR type=suffix].original` | the title would need to be defined as a prefix or suffix title
Event|EVENT_TYPE|`record.event[primary=true].type`| when producing a record from a template, this is tricky and takes special processing
Event Date|EVENT_DATE|`record.event[primary=true].date.original`|
Event Place|EVENT_PLACE| `record.event[primary=true].place.original` | 
Residence|PR_RESIDENCE| `record.event[type=residence].place.original` |
Gender|PR_SEX_CODE| `record.persona[principal=true].gender.original` | 
Age|PR_AGE_IN_YEARS| `record.persona[principal=true].age.original` | 
Race|PR_RACE_OR_COLOR| `record.persona[principal=true].characteristic[type=race].original` | 
Birth Date|PR_BIRTH_DATE| `record.event[type=birth].date.original`| principal role in event is handled in template e.g. `record.persona[principal=true].eventRole[].event[principal=true]`. If `record.type=birth` then `event.primary=true`.  This pattern follows for other events as well. 
Birthplace|PR_BIRTH_PLACE| `record.event[type=birth].place.original` | 
Christening Date|PR_CHR_DATE| `record.event[type=christening].date.original`| 
Christening Place|PR_CHR_PLACE| `record.event[type=christening].place.original`| 
Christening Age|PR_CHR_AGE_IN_YEARS| `record.persona[principal=true].age.original`| assumes this is a christening record.  If not, we have a model deficiency and "age" needs to have an "at event" reference
Father's Name|PR_FTHR_NAME| `record.persona[].name[type=name].original` | relationship to principal is created
Father's Titles & Terms|PR_FTHR_NAME_TITLES| (follow pattern in PR_NAME_TITLES) |
Father's Birthplace|PR_FTHR_BIRTH_PLACE| (follow pattern in PR_BIRTH_PLACE) | 
Father's Age|PR_FTHR_AGE_IN_YEARS| (follow pattern in PR_AGE) | age is still relative to primary event of the record
Father's Occupation|PR_FTHR_OCCUPATION| `record.persona[].characteristic[type=occupation].original` |
Mother's Name|PR_MTHR_NAME| (follow pattern in PR_NAME) | 
Mother's Titles & Terms|PR_MTHR_NAME_TITLES| (follow pattern in PR_NAME_TITLES) | 
Mother's Birthplace|PR_MTHR_BIRTH_PLACE| (follow pattern in PR_BIRTH_PLACE) | 
Mother's Age|PR_MTHR_AGE_IN_YEARS| (follow pattern in PR_AGE) | 
Paternal Grandfather's Name|PR_PGNDF_NAME| (follow pattern in PR_NAME) | 
Paternal Grandmother's Name|PR_PGNDM_NAME| (follow pattern in PR_NAME) |
Maternal Grandfather's Name|PR_MGNDF_NAME| (follow pattern in PR_NAME) |
Maternal Grandmother's Name|PR_MGNDM_NAME| (follow pattern in PR_NAME) |
Other Name(s)|OTHER_NAMES| `record.persona[principal=true].name[type=other].original` |
Reference Number|REF_ID| `record.field[fieldId="REF_ID"].original` | 
Volume|VOLUME_TITLE| `record.field[fieldId="VOLUME_TITLE"].original`| 
Page|PAGE| `record.field[fieldId="PAGE"].original` | 
Sheet Letter|SHEET_LTR| `record.field[fieldId="SHEET_LTR"].original` | 
Line Number|LINE_NBR| `record.field[{fieldId="LINE_NBR"].original` | 
Film Number|FILM_NUMBER| `record.field[{fieldId="FILM_NUMBER"].original` | 
Digital Folder Number|DIGITAL_GS_NUMBER| `record.field[fieldId="DIGITAL_GS_NUMBER"].original` | 
Image Number|IMAGE_NBR| `record.field[fieldId="IMAGE_NBR"].original`| 

Death and Burial Records
------------------------

Field | Field Id | Mapping | Notes
------|----------|---------|------
Name | PR_NAME | `record.persona[principal=true].name[type=name].original` |
Also Known As|PR_NAME_AKA| `record.persona[principal=true].name[type=also_known_as].original` |
Titles & Terms|PR_NAME_TITLES|`record.persona[principal=true].name[].parts[type=prefix OR type=suffix].original` | the title would need to be defined as a prefix or suffix title
Event|EVENT_TYPE|`record.event[primary=true].type`| when producing a record from a template, this is tricky and takes special processing
Event Date|EVENT_DATE|`record.event[primary=true].date.original`|
Event Place|EVENT_PLACE| `record.event[primary=true].place.original` |
Residence|PR_RESIDENCE| `record.event[type=residence].place.original` |
Street Address|PR_ADDRESS_STREET| `record.event[type=residence].place.part[type=address].original` |
Gender|PR_SEX_CODE| `record.persona[principal=true].gender.original` |
Age|PR_AGE_IN_YEARS| `record.persona[principal=true].age.original` |
Marital Status|PR_MARITAL_STATUS| `record.persona[principal=true].characteristic[type=marital_status].original` |
Previous Spouse|PR_PREV_WF_NAME| (follow pattern in PR_NAME) | set up relationship in template
Nationality|PR_NATIONALITY| `record.persona[principal=true].characteristic[type=national_origin].original` |
Ethnicity|PR_ETHNICITY| `record.persona[principal=true].characteristic[type=national_origin].original` | as of 7/27/11, CharacteristicType.ethnicity needs to be added
Race|PR_RACE_OR_COLOR| `record.persona[principal=true].characteristic[type=race].original` |
Occupation|PR_OCCUPATION| `record.persona[].characteristic[type=occupation].original` |
Birth Date|PR_BIRTH_DATE| `record.event[type=birth].date.original`| principal role in event is handled in template e.g. `record.persona[principal=true].eventRole[].event[principal=true]`. If `record.type=birth` then `event.primary=true`.  This pattern follows for other events as well.
Birthplace|PR_BIRTH_PLACE| `record.event[type=birth].place.original` |
Death Date|PR_DEATH_DATE| `record.event[type=death].date.original`|
Death Place|PR_DEATH_PLACE| `record.event[type=death].place.original`|
Death Age|PR_DEATH_AGE_IN_YEARS| `record.persona[principal=true].age.original` |
Estimated Birth Year|PR_ESTIMATED_BIRTH_YEAR| `record.event[type=birth].date.part[type=year].normalized` | use `interpreted` instead of `normalized` if done by a user
Burial Date|PR_BURIAL_DATE| `record.event[type=burial].date.original`|
Burial Place|PR_BURIAL_PLACE| `record.event[type=burial].place.original`|
Cemetery|CEMETERY_NAME| `record.event[type=burial].place.part[type=cemetery].original` |
Funeral Home|FUNERAL_HOME| `record.event[type=burial].place.part[type=mortuary].original` | as of 7/27/11 PlacePartType.mortuary still needs to be added.
Funeral Home Place|FUNERAL_HOME_PLACE| `record.event[type=burial].place.part[type=mortuary].original` | as of 7/27/11 PlacePartType.mortuary still needs to be added.
Obituary|PR_OBITUARY_NOTICE| `record.field[type="PR_OBITUARY_NOTICE"].original` | is this full text of the obituary, or is it the citation to which newspaper it was published in and on what date?
Father's Name|PR_FTHR_NAME| `record.persona[].name[type=name].original` | relationship to principal is created
Father's Titles & Terms|PR_FTHR_NAME_TITLES| (follow pattern in PR_NAME_TITLES) |
Father's Birthplace|PR_FTHR_BIRTH_PLACE| (follow pattern in PR_BIRTH_PLACE) |
Father's Occupation|PR_FTHR_OCCUPATION| `record.persona[].characteristic[type=occupation].original` |
Mother's Name|PR_MTHR_NAME| (follow pattern in PR_NAME) |
Mother's Titles & Terms|PR_MTHR_NAME_TITLES| (follow pattern in PR_NAME_TITLES) |
Additional Relatives|PR_ADDL_RELATIVES_IND| (create relationships as needed) |
Spouse's Name|SPOUSE_NAME| `record.persona[].name[type=name].original` | relationship to principal is created
Spouse's Titles & Terms|SPOUSE_NAME_TITLES| (follow pattern in PR_NAME_TITLES) |
Spouse's Residence|SPOUSE_RESIDENCE| (follow pattern in PR_RESIDENCE) |
Other Name(s)|OTHER_NAMES| `record.persona[principal=true].name[type=other].original` |
Informant's Name|INFORMANT_NAME| `record.persona[].name[].original | give the persona an event role with appropriate description, e.g. `record.persona[].eventRole[].description="Informant"`
Informant's Locality|INFORMANT_LOCALITY| `record.event[type=residence].place.original` | is this where the informant lives?
Reference Number|REF_ID| `record.field[fieldId="REF_ID"].original` |
Volume|VOLUME_TITLE| `record.field[fieldId="VOLUME_TITLE"].original`|
Page|PAGE| `record.field[fieldId="PAGE"].original` |
Sheet Letter|SHEET_LTR| `record.field[fieldId="SHEET_LTR"].original` |
Line Number|LINE_NBR| `record.field[{fieldId="LINE_NBR"].original` |
Film Number|FILM_NUMBER| `record.field[{fieldId="FILM_NUMBER"].original` |
Digital Folder Number|DIGITAL_GS_NUMBER| `record.field[fieldId="DIGITAL_GS_NUMBER"].original` |
Image Number|IMAGE_NBR| `record.field[fieldId="IMAGE_NBR"].original`|

Marriage Records
----------------

Field | Field Id | Mapping | Notes
------|----------|---------|------
Name | PR_NAME | `record.persona[principal=true].name[type=name].original` |
Also Known As|PR_NAME_AKA| `record.persona[principal=true].name[type=also_known_as].original` |
Titles & Terms|PR_NAME_TITLES|`record.persona[principal=true].name[].parts[type=prefix OR type=suffix].original` | the title would need to be defined as a prefix or suffix title
Event|EVENT_TYPE|`record.event[primary=true].type`| when producing a record from a template, this is tricky and takes special processing
Event Date|EVENT_DATE|`record.event[primary=true].date.original`|
Event Place|EVENT_PLACE| `record.event[primary=true].place.original` |
Residence|PR_RESIDENCE| `record.event[type=residence].place.original` |
Street Address|PR_ADDRESS_STREET| `record.event[type=residence].place.part[type=address].original` |
Gender|PR_SEX_CODE| `record.persona[principal=true].gender.original` |
Age|PR_AGE_IN_YEARS| `record.persona[principal=true].age.original` |
Marital Status|PR_MARITAL_STATUS| `record.persona[principal=true].characteristic[type=marital_status].original` |
Previous Spouse|PR_PREV_WF_NAME| (follow pattern in PR_NAME) | set up relationship in template
Nationality|PR_NATIONALITY| `record.persona[principal=true].characteristic[type=national_origin].original` |
Ethnicity|PR_ETHNICITY| `record.persona[principal=true].characteristic[type=national_origin].original` | as of 7/27/11, CharacteristicType.ethnicity needs to be added
Race|PR_RACE_OR_COLOR| `record.persona[principal=true].characteristic[type=race].original` |
Occupation|PR_OCCUPATION| `record.persona[].characteristic[type=occupation].original` |
Birth Date|PR_BIRTH_DATE| `record.event[type=birth].date.original`| principal role in event is handled in template e.g. `record.persona[principal=true].eventRole[].event[principal=true]`. If `record.type=birth` then `event.primary=true`.  This pattern follows for other events as well.
Birthplace|PR_BIRTH_PLACE| `record.event[type=birth].place.original` |
Marriage Date|MARRIAGE_DATE| `record.event[type=marriage].date.original`|
Marriage Place|MARRIAGE_PLACE| `record.event[type=marriage].place.original`|
Marriage Registration Place|MARRIAGE_REGISTRATION_PLACE| `record.event[type=marriage_registration].place.original` | 
Marriage Type|MARRIAGE_TYPE| `record.field[fieldId="MARRIAGE_TYPE"].original` | what kind of data is this?
Intended Marriage Date|INTENDED_MARRIAGE_DATE| `record.event[type=marriage_intent].date.original` | as of 7/27/11, EventType.marriage_intent needs to be added.
Intended Marriage Place|INTENDED_MARRIAGE_PLACE| `record.event[type=marriage_intent].place.original`| as of 7/27/11, EventType.marriage_intent needs to be added.
Marriage Date Note|NOTE_MARRIAGE_DATE| `record.event[type=marriage_notice].date.original`|
Marriage Place Note|NOTE_MARRIAGE_PLACE| `record.event[type=marriage_notice].place.original`|
Estimated Birth Year|PR_ESTIMATED_BIRTH_YEAR| `record.event[type=birth].date.part[type=year].normalized` | use `interpreted` instead of `normalized` if done by a user
Father's Name|PR_FTHR_NAME| `record.persona[].name[type=name].original` | relationship to principal is created
Father's Titles & Terms|PR_FTHR_NAME_TITLES| (follow pattern in PR_NAME_TITLES) |
Father's Birthplace|PR_FTHR_BIRTH_PLACE| (follow pattern in PR_BIRTH_PLACE) |
Father's Occupation|PR_FTHR_OCCUPATION| `record.persona[].characteristic[type=occupation].original` |
Mother's Name|PR_MTHR_NAME| (follow pattern in PR_NAME) |
Mother's Titles & Terms|PR_MTHR_NAME_TITLES| (follow pattern in PR_NAME_TITLES) |
Mother's Birthplace|PR_MTHR_BIRTH_PLACE| (follow pattern in PR_BIRTH_PLACE) |
Paternal Grandfather's Name|PR_PGNDF_NAME| (follow pattern in PR_NAME) |
Paternal Grandmother's Name|PR_PGNDM_NAME| (follow pattern in PR_NAME) |
Maternal Grandfather's Name|PR_MGNDF_NAME| (follow pattern in PR_NAME) |
Maternal Grandmother's Name|PR_MGNDM_NAME| (follow pattern in PR_NAME) |
Additional Relatives|PR_ADDL_RELATIVES_IND| (create relationships as needed) |
Spouse's Name|SPOUSE_NAME| `record.persona[].name[type=name].original` | relationship to principal is created
Spouse's Titles & Terms|SPOUSE_NAME_TITLES| (follow pattern in PR_NAME_TITLES) |
Spouse's Residence|SPOUSE_RESIDENCE| (follow pattern in PR_RESIDENCE) |
Spouse's Gender|SPOUSE_SEX_CODE| (follow pattern in PR_SEX_CODE) |
Spouse's Age|SPOUSE_AGE_IN_YEARS| (follow pattern in PR_AGE_IN_YEARS) |
Spouse's Marital Status|SPOUSE_MARITAL_STATUS| (follow pattern in PR_MARITAL_STATUS) |
Spouse's Previous Husband|SPOUSE_PREV_HS_NAME| (follow pattern in PR_PREV_WF_NAME) |
Spouse's Race |SPOUSE_RACE_OR_COLOR| (follow pattern in PR_RACE_OR_COLOR) |
Spouse's Birth Date|SPOUSE_BIRTH_DATE| (follow pattern in PR_BIRTH_DATE) |
Spouse's Birthplace|SPOUSE_BIRTH_PLACE| (follow pattern in PR_BIRTH_PLACE) |
Spouse's Estimated Birth Year|SPOUSE_ESTIMATED_BIRTH_YEAR| `record.event[type=birth].date.part[type=year].original` |
Spouse's Father|SPOUSE_FTHR_NAME| (follow pattern in PR_NAME) | relationship to spouse is created as needed.
Spouse's Father's Titles & Terms |SPOUSE_FTHR_NAME_TITLES| (follow pattern in PR_NAME_TITLES) |
Spouse's Mother|SPOUSE_MTHR_NAME| (follow pattern in PR_NAME) |
Spouse's Mother's Titles & Terms |SPOUSE_MTHR_NAME_TITLES| (follow pattern in PR_NAME_TITLES) |
Spouse's Paternal Grandfather|SPOUSE_PGNDF_NAME| (follow pattern in PR_NAME_TITLES) |
Spouse's Paternal Grandmother's Name|SPOUSE_PGNDM_NAME| (follow pattern in PR_NAME_TITLES) |
Spouse's Maternal Grandfather's Name|SPOUSE_MGNDF_NAME| (follow pattern in PR_NAME_TITLES) |
Spouse's Maternal Grandmother's Name|SPOUSE_MGNDM_NAME|(follow pattern in PR_NAME_TITLES) |
Other Name(s)|OTHER_NAMES| `record.persona[principal=true].name[type=other].original` |
Reference Number|REF_ID| `record.field[fieldId="REF_ID"].original` |
Volume|VOLUME_TITLE| `record.field[fieldId="VOLUME_TITLE"].original`|
Page|PAGE| `record.field[fieldId="PAGE"].original` |
Sheet Letter|SHEET_LTR| `record.field[fieldId="SHEET_LTR"].original` |
Line Number|LINE_NBR| `record.field[{fieldId="LINE_NBR"].original` |
Film Number|FILM_NUMBER| `record.field[{fieldId="FILM_NUMBER"].original` |
Digital Folder Number|DIGITAL_GS_NUMBER| `record.field[fieldId="DIGITAL_GS_NUMBER"].original` |
Image Number|IMAGE_NBR| `record.field[fieldId="IMAGE_NBR"].original`|

Mixed Vital Records
-------------------

Field | Field Id | Mapping | Notes
------|----------|---------|------
Name | PR_NAME | `record.persona[principal=true].name[type=name].original` |
Also Known As|PR_NAME_AKA| `record.persona[principal=true].name[type=also_known_as].original` |
Titles & Terms|PR_NAME_TITLES|`record.persona[principal=true].name[].parts[type=prefix OR type=suffix].original` | the title would need to be defined as a prefix or suffix title
Event|EVENT_TYPE|`record.event[primary=true].type`| when producing a record from a template, this is tricky and takes special processing
Event Date|EVENT_DATE|`record.event[primary=true].date.original`|
Event Place|EVENT_PLACE| `record.event[primary=true].place.original` |
Residence|PR_RESIDENCE| `record.event[type=residence].place.original` |
Street Address|PR_ADDRESS_STREET| `record.event[type=residence].place.part[type=address].original` |
Gender|PR_SEX_CODE| `record.persona[principal=true].gender.original` |
Age|PR_AGE_IN_YEARS| `record.persona[principal=true].age.original` |
Marital Status|PR_MARITAL_STATUS| `record.persona[principal=true].characteristic[type=marital_status].original` |
Previous Spouse|PR_PREV_WF_NAME| (follow pattern in PR_NAME) | set up relationship in template
Nationality|PR_NATIONALITY| `record.persona[principal=true].characteristic[type=national_origin].original` |
Ethnicity|PR_ETHNICITY| `record.persona[principal=true].characteristic[type=national_origin].original` | as of 7/27/11, CharacteristicType.ethnicity needs to be added
Race|PR_RACE_OR_COLOR| `record.persona[principal=true].characteristic[type=race].original` |
Occupation|PR_OCCUPATION| `record.persona[].characteristic[type=occupation].original` |
Birth Date|PR_BIRTH_DATE| `record.event[type=birth].date.original`| principal role in event is handled in template e.g. `record.persona[principal=true].eventRole[].event[principal=true]`. If `record.type=birth` then `event.primary=true`.  This pattern follows for other events as well.
Birthplace|PR_BIRTH_PLACE| `record.event[type=birth].place.original` |
Christening Date|PR_CHR_DATE| `record.event[type=christening].date.original`|
Christening Place|PR_CHR_PLACE| `record.event[type=christening].place.original`|
Christening Age|PR_CHR_AGE_IN_YEARS| `record.persona[principal=true].age.original`| assumes this is a christening record.  If not, we have a model deficiency and "age" needs to have an "at event" reference
Marriage Date|MARRIAGE_DATE| `record.event[type=marriage].date.original`|
Marriage Place|MARRIAGE_PLACE| `record.event[type=marriage].place.original`|
Marriage Registration Place|MARRIAGE_REGISTRATION_PLACE| `record.event[type=marriage_registration].place.original` |
Marriage Type|MARRIAGE_TYPE| `record.field[fieldId="MARRIAGE_TYPE"].original` | what kind of data is this?
Intended Marriage Date|INTENDED_MARRIAGE_DATE| `record.event[type=marriage_intent].date.original` | as of 7/27/11, EventType.marriage_intent needs to be added.
Intended Marriage Place|INTENDED_MARRIAGE_PLACE| `record.event[type=marriage_intent].place.original`| as of 7/27/11, EventType.marriage_intent needs to be added.
Marriage Date Note|NOTE_MARRIAGE_DATE| `record.event[type=marriage_notice].date.original`|
Marriage Place Note|NOTE_MARRIAGE_PLACE| `record.event[type=marriage_notice].place.original`|
Death Date|PR_DEATH_DATE| `record.event[type=death].date.original`|
Death Place|PR_DEATH_PLACE| `record.event[type=death].place.original`|
Death Age|PR_DEATH_AGE_IN_YEARS| `record.persona[principal=true].age.original` |
Estimated Birth Year|PR_ESTIMATED_BIRTH_YEAR| `record.event[type=birth].date.part[type=year].normalized` | use `interpreted` instead of `normalized` if done by a user
Burial Date|PR_BURIAL_DATE| `record.event[type=burial].date.original`|
Burial Place|PR_BURIAL_PLACE| `record.event[type=burial].place.original`|
Cemetery|CEMETERY_NAME| `record.event[type=burial].place.part[type=cemetery].original` |
Funeral Home|FUNERAL_HOME| `record.event[type=burial].place.part[type=mortuary].original` | as of 7/27/11 PlacePartType.mortuary still needs to be added.
Father's Name|PR_FTHR_NAME| `record.persona[].name[type=name].original` | relationship to principal is created
Father's Titles & Terms|PR_FTHR_NAME_TITLES| (follow pattern in PR_NAME_TITLES) |
Father's Birthplace|PR_FTHR_BIRTH_PLACE| (follow pattern in PR_BIRTH_PLACE) |
Father's Age|PR_FTHR_AGE_IN_YEARS| (follow pattern in PR_AGE) | age is still relative to primary event of the record
Father's Occupation|PR_FTHR_OCCUPATION| `record.persona[].characteristic[type=occupation].original` |
Mother's Name|PR_MTHR_NAME| (follow pattern in PR_NAME) |
Mother's Titles & Terms|PR_MTHR_NAME_TITLES| (follow pattern in PR_NAME_TITLES) |
Mother's Birthplace|PR_MTHR_BIRTH_PLACE| (follow pattern in PR_BIRTH_PLACE) |
Mother's Age|PR_MTHR_AGE_IN_YEARS| (follow pattern in PR_AGE) |
Paternal Grandfather's Name|PR_PGNDF_NAME| (follow pattern in PR_NAME) |
Paternal Grandmother's Name|PR_PGNDM_NAME| (follow pattern in PR_NAME) |
Maternal Grandfather's Name|PR_MGNDF_NAME| (follow pattern in PR_NAME) |
Maternal Grandmother's Name|PR_MGNDM_NAME| (follow pattern in PR_NAME) |
Additional Relatives|PR_ADDL_RELATIVES_IND| (create relationships as needed) |
Spouse's Name|SPOUSE_NAME| `record.persona[].name[type=name].original` | relationship to principal is created
Spouse's Titles & Terms|SPOUSE_NAME_TITLES| (follow pattern in PR_NAME_TITLES) |
Spouse's Residence|SPOUSE_RESIDENCE| (follow pattern in PR_RESIDENCE) |
Spouse's Gender|SPOUSE_SEX_CODE| (follow pattern in PR_SEX_CODE) |
Spouse's Age|SPOUSE_AGE_IN_YEARS| (follow pattern in PR_AGE_IN_YEARS) |
Spouse's Marital Status|SPOUSE_MARITAL_STATUS| (follow pattern in PR_MARITAL_STATUS) |
Spouse's Previous Husband|SPOUSE_PREV_HS_NAME| (follow pattern in PR_PREV_WF_NAME) |
Spouse's Race |SPOUSE_RACE_OR_COLOR| (follow pattern in PR_RACE_OR_COLOR) |
Spouse's Birth Date|SPOUSE_BIRTH_DATE| (follow pattern in PR_BIRTH_DATE) |
Spouse's Birthplace|SPOUSE_BIRTH_PLACE| (follow pattern in PR_BIRTH_PLACE) |
Spouse's Estimated Birth Year|SPOUSE_ESTIMATED_BIRTH_YEAR| `record.event[type=birth].date.part[type=year].original` |
Spouse's Father|SPOUSE_FTHR_NAME| (follow pattern in PR_NAME) | relationship to spouse is created as needed.
Spouse's Father's Titles & Terms |SPOUSE_FTHR_NAME_TITLES| (follow pattern in PR_NAME_TITLES) |
Spouse's Mother|SPOUSE_MTHR_NAME| (follow pattern in PR_NAME) |
Spouse's Mother's Titles & Terms |SPOUSE_MTHR_NAME_TITLES| (follow pattern in PR_NAME_TITLES) |
Spouse's Paternal Grandfather|SPOUSE_PGNDF_NAME| (follow pattern in PR_NAME_TITLES) |
Spouse's Paternal Grandmother's Name|SPOUSE_PGNDM_NAME| (follow pattern in PR_NAME_TITLES) |
Spouse's Maternal Grandfather's Name|SPOUSE_MGNDF_NAME| (follow pattern in PR_NAME_TITLES) |
Spouse's Maternal Grandmother's Name|SPOUSE_MGNDM_NAME|(follow pattern in PR_NAME_TITLES) |
Other Name(s)|OTHER_NAMES| `record.persona[principal=true].name[type=other].original` |
Reference Number|REF_ID| `record.field[fieldId="REF_ID"].original` |
Volume|VOLUME_TITLE| `record.field[fieldId="VOLUME_TITLE"].original`|
Page|PAGE| `record.field[fieldId="PAGE"].original` |
Sheet Letter|SHEET_LTR| `record.field[fieldId="SHEET_LTR"].original` |
Line Number|LINE_NBR| `record.field[{fieldId="LINE_NBR"].original` |
Film Number|FILM_NUMBER| `record.field[{fieldId="FILM_NUMBER"].original` |
Digital Folder Number|DIGITAL_GS_NUMBER| `record.field[fieldId="DIGITAL_GS_NUMBER"].original` |
Image Number|IMAGE_NBR| `record.field[fieldId="IMAGE_NBR"].original`|

Census Records
--------------

Field | Field Id | Mapping | Notes
------|----------|---------|------
Name | PR_NAME | `record.persona[principal=true].name[type=name].original` |
Also Known As|PR_NAME_AKA| `record.persona[principal=true].name[type=also_known_as].original` |
Titles & Terms|PR_NAME_TITLES|`record.persona[principal=true].name[].parts[type=prefix OR type=suffix].original` | the title would need to be defined as a prefix or suffix title
Event|EVENT_TYPE|`record.event[primary=true].type`| when producing a record from a template, this is tricky and takes special processing
Event Date|EVENT_DATE|`record.event[primary=true].date.original`|
Event Place|EVENT_PLACE| `record.event[primary=true].place.original` |
Residence|PR_RESIDENCE| `record.event[type=residence].place.original` |
Street Address|PR_ADDRESS_STREET| `record.event[type=residence].place.part[type=address].original` |
Gender|PR_SEX_CODE| `record.persona[principal=true].gender.original` |
Age|PR_AGE_IN_YEARS| `record.persona[principal=true].age.original` |
Marital Status|PR_MARITAL_STATUS| `record.persona[principal=true].characteristic[type=marital_status].original` |
Nationality|PR_NATIONALITY| `record.persona[principal=true].characteristic[type=national_origin].original` |
Ethnicity|PR_ETHNICITY| `record.persona[principal=true].characteristic[type=national_origin].original` | as of 7/27/11, CharacteristicType.ethnicity needs to be added
Race|PR_RACE_OR_COLOR| `record.persona[principal=true].characteristic[type=race].original` |
Alien or Citizen|PR_CITIZEN_US_IND| `record.persona[].characteristic[type=citizen].original`| as of 7/27/11, CharacteristicType.citizen needs to be added.
Foreign Born|PR_NATIVITY_OTHER_COUNTRIES| `record.persona[principal=true].characteristic[type=national_origin].original`|
Occupation|PR_OCCUPATION| `record.persona[].characteristic[type=occupation].original` |
Relationship to Head of Household|PR_RELATIONSHIP_TO_HEAD| (set up relationship) |
Religion|PR_RELIGION| `record.persona[principal=true].characteristic[type=religious_affiliation].original`|
Military Regiment|PR_REGIMENT| `record.persona[].characteristic[type=military_regiment].original`| as of 7/27/11, CharacteristicType.military_regiment needs to be added.
Military Rank|PR_RANK| `record.persona[].characteristic[type=military_rank].original`| as of 7/27/11, CharacteristicType.military_rank needs to be added.
Company or Battery|PR_COMPANY| `record.persona[].characteristic[type=military_company].original`| as of 7/27/11, CharacteristicType.military_company needs to be added.
Arrival Year|PR_ARRIVAL_YEAR| `record.event[type=immigration].date.part[type=year].original`|
Military Service Location|PR_MILITARY_SERVICE_LOCATION| `record.event[type=military_service].place.original`| 
Father's Name|PR_FTHR_NAME| `record.persona[].name[type=name].original` | relationship to principal is created
Father's Titles & Terms|PR_FTHR_NAME_TITLES| (follow pattern in PR_NAME_TITLES) |
Father's Birthplace|PR_FTHR_BIRTH_PLACE| (follow pattern in PR_BIRTH_PLACE) |
Father's Age|PR_FTHR_AGE_IN_YEARS| (follow pattern in PR_AGE) | age is still relative to primary event of the record
Father's Occupation|PR_FTHR_OCCUPATION| `record.persona[].characteristic[type=occupation].original` |
Mother's Name|PR_MTHR_NAME| (follow pattern in PR_NAME) |
Mother's Titles & Terms|PR_MTHR_NAME_TITLES| (follow pattern in PR_NAME_TITLES) |
Mother's Birthplace|PR_MTHR_BIRTH_PLACE| (follow pattern in PR_BIRTH_PLACE) |
Mother's Age|PR_MTHR_AGE_IN_YEARS| (follow pattern in PR_AGE) |
Paternal Grandfather's Name|PR_PGNDF_NAME| (follow pattern in PR_NAME) |
Paternal Grandmother's Name|PR_PGNDM_NAME| (follow pattern in PR_NAME) |
Maternal Grandfather's Name|PR_MGNDF_NAME| (follow pattern in PR_NAME) |
Maternal Grandmother's Name|PR_MGNDM_NAME| (follow pattern in PR_NAME) |
Additional Relatives|PR_ADDL_RELATIVES_IND| (create relationships as needed) |
Spouse's Name|SPOUSE_NAME| `record.persona[].name[type=name].original` | relationship to principal is created
Spouse's Titles & Terms|SPOUSE_NAME_TITLES| (follow pattern in PR_NAME_TITLES) |
Spouse's Residence|SPOUSE_RESIDENCE| (follow pattern in PR_RESIDENCE) |
Spouse's Gender|SPOUSE_SEX_CODE| (follow pattern in PR_SEX_CODE) |
Spouse's Age|SPOUSE_AGE_IN_YEARS| (follow pattern in PR_AGE_IN_YEARS) |
Spouse's Marital Status|SPOUSE_MARITAL_STATUS| (follow pattern in PR_MARITAL_STATUS) |
Spouse's Race |SPOUSE_RACE_OR_COLOR| (follow pattern in PR_RACE_OR_COLOR) |
Spouse's Birth Date|SPOUSE_BIRTH_DATE| (follow pattern in PR_BIRTH_DATE) |
Spouse's Birthplace|SPOUSE_BIRTH_PLACE| (follow pattern in PR_BIRTH_PLACE) |
Spouse's Estimated Birth Year|SPOUSE_ESTIMATED_BIRTH_YEAR| `record.event[type=birth].date.part[type=year].original` |
Spouse's Father|SPOUSE_FTHR_NAME| (follow pattern in PR_NAME) | relationship to spouse is created as needed.
Spouse's Father's Titles & Terms |SPOUSE_FTHR_NAME_TITLES| (follow pattern in PR_NAME_TITLES) |
Spouse's Mother|SPOUSE_MTHR_NAME| (follow pattern in PR_NAME) |
Spouse's Mother's Titles & Terms |SPOUSE_MTHR_NAME_TITLES| (follow pattern in PR_NAME_TITLES) |
Spouse's Paternal Grandfather|SPOUSE_PGNDF_NAME| (follow pattern in PR_NAME_TITLES) |
Spouse's Paternal Grandmother's Name|SPOUSE_PGNDM_NAME| (follow pattern in PR_NAME_TITLES) |
Spouse's Maternal Grandfather's Name|SPOUSE_MGNDF_NAME| (follow pattern in PR_NAME_TITLES) |
Spouse's Maternal Grandmother's Name|SPOUSE_MGNDM_NAME|(follow pattern in PR_NAME_TITLES) |
Other Name(s)|OTHER_NAMES| `record.persona[principal=true].name[type=other].original` |
File Name|FILE_NAME| `record.field[fieldId="FILE_NAME"].original` |
Court|COURT_NAME| `record.field[fieldId="COURT_NAME"].original` |
Court Folder Name|FOLDER_LABEL| `record.field[fieldId="FOLDER_LABEL"].original` |
Clerk's Locality|CLERKS_LOCALITY| `record.field[fieldId="CLERKS_LOCALITY"].original` |
Estimated Precinct Locality|EVENT_PRECINCT_LOCALITY_EST| `record.field[fieldId="EVENT_PRECINCT_LOCALITY_EST"].original` |
Enumeration Place|EVENT_ENUMERATION_PLACE| `record.field[fieldId="EVENT_ENUMERATION_PLACE"].original` |
Family Number|HOUSEHOLD_ID| `record.field[type=household_id AND fieldId="HOUSEHOLD_ID"].original`|
Document Number|DOCUMENT_NUMBER| `record.field[fieldId="DOCUMENT_NUMBER"].original` |
Reference Number|REF_ID| `record.field[fieldId="REF_ID"].original` |
Volume|VOLUME_TITLE| `record.field[fieldId="VOLUME_TITLE"].original`|
Page|PAGE| `record.field[fieldId="PAGE"].original` |
Sheet Letter|SHEET_LTR| `record.field[fieldId="SHEET_LTR"].original` |
Line Number|LINE_NBR| `record.field[{fieldId="LINE_NBR"].original` |
Film Number|FILM_NUMBER| `record.field[{fieldId="FILM_NUMBER"].original` |
Digital Folder Number|DIGITAL_GS_NUMBER| `record.field[fieldId="DIGITAL_GS_NUMBER"].original` |
Image Number|IMAGE_NBR| `record.field[fieldId="IMAGE_NBR"].original`|
First Image Number|IMAGE_START| `record.field[fieldId="IMAGE_START"].original` | What kind of data goes in here?
Last Image Number|IMAGE_END| `record.field[fieldId="IMAGE_END"].original` | What kind of data goes in here?
Number of Images|NUMBER_OF_IMAGES| `record.field[fieldId="NUMBER_OF_IMAGES"].original` | What kind of data goes in here?

Probate Records
---------------

Field | Field Id | Mapping | Notes
------|----------|---------|------
Name | PR_NAME | `record.persona[principal=true].name[type=name].original` |
Also Known As|PR_NAME_AKA| `record.persona[principal=true].name[type=also_known_as].original` |
Titles & Terms|PR_NAME_TITLES|`record.persona[principal=true].name[].parts[type=prefix OR type=suffix].original` | the title would need to be defined as a prefix or suffix title
Event|EVENT_TYPE|`record.event[primary=true].type`| when producing a record from a template, this is tricky and takes special processing
Event Date|EVENT_DATE|`record.event[primary=true].date.original`|
Event Place|EVENT_PLACE| `record.event[primary=true].place.original` |
Gender|PR_SEX_CODE| `record.persona[principal=true].gender.original` |
Age|PR_AGE_IN_YEARS| `record.persona[principal=true].age.original` |
Marital Status|PR_MARITAL_STATUS| `record.persona[principal=true].characteristic[type=marital_status].original` |
Occupation|PR_OCCUPATION| `record.persona[].characteristic[type=occupation].original` |
Military Regiment|PR_REGIMENT| `record.persona[].characteristic[type=military_regiment].original`| as of 7/27/11, CharacteristicType.military_regiment needs to be added.
Military Service Branch|PR_MILITARY_UNIT| `record.persona[].characteristic[type=military_service_branch].original`| as of 7/27/11, CharacteristicType.military_service_branch needs to be added. |
Military Rank|PR_RANK| `record.persona[].characteristic[type=military_rank].original`| as of 7/27/11, CharacteristicType.military_rank needs to be added.
Intended Marriage Place|INTENDED_MARRIAGE_PLACE| |
Death Date|PR_DEATH_DATE| `record.event[type=death].date.original`|
Death Place|PR_DEATH_PLACE| `record.event[type=death].place.original`|
Death Age|PR_DEATH_AGE_IN_YEARS| `record.persona[principal=true].age.original` |
Estimated Birth Year|PR_ESTIMATED_BIRTH_YEAR| `record.event[type=birth].date.part[type=year].normalized` | use `interpreted` instead of `normalized` if done by a user
Burial Date|PR_BURIAL_DATE| `record.event[type=burial].date.original`|
Burial Place|PR_BURIAL_PLACE| `record.event[type=burial].place.original`|
Cemetery|CEMETERY_NAME| `record.event[type=burial].place.part[type=cemetery].original` |
Funeral Home|FUNERAL_HOME| `record.event[type=burial].place.part[type=mortuary].original` | as of 7/27/11 PlacePartType.mortuary still needs to be added.
Father's Name|PR_FTHR_NAME| `record.persona[].name[type=name].original` | relationship to principal is created
Father's Titles & Terms|PR_FTHR_NAME_TITLES| (follow pattern in PR_NAME_TITLES) |
Father's Birthplace|PR_FTHR_BIRTH_PLACE| (follow pattern in PR_BIRTH_PLACE) |
Father's Age|PR_FTHR_AGE_IN_YEARS| (follow pattern in PR_AGE) | age is still relative to primary event of the record
Father's Occupation|PR_FTHR_OCCUPATION| `record.persona[].characteristic[type=occupation].original` |
Mother's Name|PR_MTHR_NAME| (follow pattern in PR_NAME) |
Mother's Titles & Terms|PR_MTHR_NAME_TITLES| (follow pattern in PR_NAME_TITLES) |
Mother's Birthplace|PR_MTHR_BIRTH_PLACE| (follow pattern in PR_BIRTH_PLACE) |
Mother's Age|PR_MTHR_AGE_IN_YEARS| (follow pattern in PR_AGE) |
Paternal Grandfather's Name|PR_PGNDF_NAME| (follow pattern in PR_NAME) |
Paternal Grandmother's Name|PR_PGNDM_NAME| (follow pattern in PR_NAME) |
Maternal Grandfather's Name|PR_MGNDF_NAME| (follow pattern in PR_NAME) |
Maternal Grandmother's Name|PR_MGNDM_NAME| (follow pattern in PR_NAME) |
Additional Relatives|PR_ADDL_RELATIVES_IND| (create relationships as needed) |
Spouse's Name|SPOUSE_NAME| `record.persona[].name[type=name].original` | relationship to principal is created
Spouse's Titles & Terms|SPOUSE_NAME_TITLES| (follow pattern in PR_NAME_TITLES) |
Spouse's Residence|SPOUSE_RESIDENCE| (follow pattern in PR_RESIDENCE) |
Spouse's Gender|SPOUSE_SEX_CODE| (follow pattern in PR_SEX_CODE) |
Spouse's Age|SPOUSE_AGE_IN_YEARS| (follow pattern in PR_AGE_IN_YEARS) |
Spouse's Marital Status|SPOUSE_MARITAL_STATUS| (follow pattern in PR_MARITAL_STATUS) |
Spouse's Previous Husband|SPOUSE_PREV_HS_NAME| (follow pattern in PR_PREV_WF_NAME) |
Spouse's Race |SPOUSE_RACE_OR_COLOR| (follow pattern in PR_RACE_OR_COLOR) |
Spouse's Birth Date|SPOUSE_BIRTH_DATE| (follow pattern in PR_BIRTH_DATE) |
Spouse's Birthplace|SPOUSE_BIRTH_PLACE| (follow pattern in PR_BIRTH_PLACE) |
Spouse's Estimated Birth Year|SPOUSE_ESTIMATED_BIRTH_YEAR| `record.event[type=birth].date.part[type=year].original` |
Spouse's Father|SPOUSE_FTHR_NAME| (follow pattern in PR_NAME) | relationship to spouse is created as needed.
Spouse's Father's Titles & Terms |SPOUSE_FTHR_NAME_TITLES| (follow pattern in PR_NAME_TITLES) |
Spouse's Mother|SPOUSE_MTHR_NAME| (follow pattern in PR_NAME) |
Spouse's Mother's Titles & Terms |SPOUSE_MTHR_NAME_TITLES| (follow pattern in PR_NAME_TITLES) |
Spouse's Paternal Grandfather|SPOUSE_PGNDF_NAME| (follow pattern in PR_NAME_TITLES) |
Spouse's Paternal Grandmother's Name|SPOUSE_PGNDM_NAME| (follow pattern in PR_NAME_TITLES) |
Spouse's Maternal Grandfather's Name|SPOUSE_MGNDF_NAME| (follow pattern in PR_NAME_TITLES) |
Spouse's Maternal Grandmother's Name|SPOUSE_MGNDM_NAME|(follow pattern in PR_NAME_TITLES) |
Other Name(s)|OTHER_NAMES| `record.persona[principal=true].name[type=other].original` |
Probate Place|PROBATE_PLACE| `record.field[fieldId="PROBATE_PLACE"].original` |
Probate Estate Place|PROBATE_ESTATE_PLACE| `record.field[fieldId="PROBATE_ESTATE_PLACE"].original` |
Estate Type|ESTATE_TYPE| `record.field[fieldId="ESTATE_TYPE"].original` |
File Name|FILE_NAME| `record.field[fieldId="FILE_NAME"].original` |
Court|COURT_NAME| `record.field[fieldId="COURT_NAME"].original` |
Court Folder Name|FOLDER_LABEL| `record.field[fieldId="FOLDER_LABEL"].original` |
Clerk's Locality|CLERKS_LOCALITY| `record.field[fieldId="CLERKS_LOCALITY"].original` |
Estimated Precinct Locality|EVENT_PRECINCT_LOCALITY_EST| `record.field[fieldId="EVENT_PRECINCT_LOCALITY_EST"].original` |
Enumeration Place|EVENT_ENUMERATION_PLACE| `record.field[fieldId="EVENT_ENUMERATION_PLACE"].original` |
Document Number|DOCUMENT_NUMBER| `record.field[fieldId="DOCUMENT_NUMBER"].original` |
Reference Number|REF_ID| `record.field[fieldId="REF_ID"].original` |
Volume|VOLUME_TITLE| `record.field[fieldId="VOLUME_TITLE"].original`|
Page|PAGE| `record.field[fieldId="PAGE"].original` |
Sheet Letter|SHEET_LTR| `record.field[fieldId="SHEET_LTR"].original` |
Line Number|LINE_NBR| `record.field[{fieldId="LINE_NBR"].original` |
Film Number|FILM_NUMBER| `record.field[{fieldId="FILM_NUMBER"].original` |
Digital Folder Number|DIGITAL_GS_NUMBER| `record.field[fieldId="DIGITAL_GS_NUMBER"].original` |
Image Number|IMAGE_NBR| `record.field[fieldId="IMAGE_NBR"].original`|
First Image Number|IMAGE_START| `record.field[fieldId="IMAGE_START"].original` | What kind of data goes in here?
Last Image Number|IMAGE_END| `record.field[fieldId="IMAGE_END"].original` | What kind of data goes in here?
Number of Images|NUMBER_OF_IMAGES| `record.field[fieldId="NUMBER_OF_IMAGES"].original` | What kind of data goes in here?

Pension Records
---------------

Field | Field Id | Mapping | Notes
------|----------|---------|------
Name | PR_NAME | `record.persona[principal=true].name[type=name].original` |
Titles & Terms|PR_NAME_TITLES|`record.persona[principal=true].name[].parts[type=prefix OR type=suffix].original` | the title would need to be defined as a prefix or suffix title
Event|EVENT_TYPE|`record.event[primary=true].type`| when producing a record from a template, this is tricky and takes special processing
Event Date|EVENT_DATE|`record.event[primary=true].date.original`|
Age|PR_AGE_IN_YEARS| `record.persona[principal=true].age.original` |
Military Regiment|PR_REGIMENT| `record.persona[].characteristic[type=military_regiment].original`| as of 7/27/11, CharacteristicType.military_regiment needs to be added.
Military Service Branch|PR_MILITARY_UNIT| `record.persona[].characteristic[type=military_service_branch].original`| as of 7/27/11, CharacteristicType.military_service_branch needs to be added. |
Company or Battery|PR_COMPANY| `record.persona[].characteristic[type=military_company].original`| as of 7/27/11, CharacteristicType.military_company needs to be added.
Military Service Location|PR_MILITARY_SERVICE_LOCATION| `record.event[type=military_service].place.original`|
Death Date|PR_DEATH_DATE| `record.event[type=death].date.original`|
Death Place|PR_DEATH_PLACE| `record.event[type=death].place.original`|
Other Name(s)|OTHER_NAMES| `record.persona[principal=true].name[type=other].original` |
Reference Number|REF_ID| `record.field[fieldId="REF_ID"].original` |
Volume|VOLUME_TITLE| `record.field[fieldId="VOLUME_TITLE"].original`|
Page|PAGE| `record.field[fieldId="PAGE"].original` |
NARA Publication Title|NARA_PUBLICATION_TITLE| `record.field[fieldId="NARA_PUBLICATION_TITLE"].original` | should be used when forming the proper citation.
NARA Publication Number|NARA_PUBLICATION_NUMBER| `record.field[fieldId="NARA_PUBLICATION_NUMBER"].original` | should be used when forming the proper citation.
NARA Roll Number|NARA_ROLL_NUMBER| `record.field[fieldId="NARA_ROLL_NUMBER"].original` | should be used when forming the proper citation.
Film Number|FILM_NUMBER| `record.field[fieldId="FILM_NUMBER"].original` |
Digital Folder Number|DIGITAL_GS_NUMBER|`record.field[fieldId="DIGITAL_GS_NUMBER"].original` |
Image Number|IMAGE_NBR|`record.field[fieldId="IMAGE_NBR"].original` |

Military Records
----------------

Field | Field Id | Mapping | Notes
------|----------|---------|------
Name | PR_NAME | `record.persona[principal=true].name[type=name].original` |
Titles & Terms|PR_NAME_TITLES|`record.persona[principal=true].name[].parts[type=prefix OR type=suffix].original` | the title would need to be defined as a prefix or suffix title
Event|EVENT_TYPE|`record.event[primary=true].type`| when producing a record from a template, this is tricky and takes special processing
Event Date|EVENT_DATE|`record.event[primary=true].date.original`|
Event Place|EVENT_PLACE| `record.event[primary=true].place.original` |
Age|PR_AGE_IN_YEARS| `record.persona[principal=true].age.original` |
Military Regiment|PR_REGIMENT| `record.persona[].characteristic[type=military_regiment].original`| as of 7/27/11, CharacteristicType.military_regiment needs to be added.
Military Service Branch|PR_MILITARY_UNIT| `record.persona[].characteristic[type=military_service_branch].original`| as of 7/27/11, CharacteristicType.military_service_branch needs to be added. |
Company or Battery|PR_COMPANY| `record.persona[].characteristic[type=military_company].original`| as of 7/27/11, CharacteristicType.military_company needs to be added.
Military Service Location|PR_MILITARY_SERVICE_LOCATION| `record.event[type=military_service].place.original`|
Estimated Birth Year|PR_ESTIMATED_BIRTH_YEAR| `record.event[type=birth].date.part[type=year].normalized` | use `interpreted` instead of `normalized` if done by a user
Other Name(s)|OTHER_NAMES| `record.persona[principal=true].name[type=other].original` |
Reference Number|REF_ID| `record.field[fieldId="REF_ID"].original` |
Volume|VOLUME_TITLE| `record.field[fieldId="VOLUME_TITLE"].original`|
Page|PAGE| `record.field[fieldId="PAGE"].original` |
NARA Publication Title|NARA_PUBLICATION_TITLE| `record.field[fieldId="NARA_PUBLICATION_TITLE"].original` | should be used when forming the proper citation.
NARA Publication Number|NARA_PUBLICATION_NUMBER| `record.field[fieldId="NARA_PUBLICATION_NUMBER"].original` | should be used when forming the proper citation.
NARA Roll Number|NARA_ROLL_NUMBER| `record.field[fieldId="NARA_ROLL_NUMBER"].original` | should be used when forming the proper citation.
Film Number|FILM_NUMBER| `record.field[fieldId="FILM_NUMBER"].original` |
Digital Folder Number|DIGITAL_GS_NUMBER|`record.field[fieldId="DIGITAL_GS_NUMBER"].original` |
Image Number|IMAGE_NBR|`record.field[fieldId="IMAGE_NBR"].original` |
