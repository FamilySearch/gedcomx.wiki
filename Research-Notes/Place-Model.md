## Notice

This document is considered as a research note and does not necessarily reflect current thinking and decisions. It was preserved
for historical purposes.

# Place Model

[Issue #79](https://github.com/FamilySearch/gedcomx/issues/79) has triggered an extended discussion on what sort of Place model would best meet the needs
of the genealogical community. This page is intended as a spot to put use cases, requirements, and proposals with summaries of the arguments for and against.
Hopefully it results in more focused discussion and, ultimately, a consensus on the best way to proceed.

# Requirements

When referring to a place, we must be able to...
* …refer to a place in terms of one or more of the following attributes:
    * …represent [0..1] an "original" place name (or the what-is-known-but-not-yet-identified place name)
        * Use Case: original was given as _West Vlaenderen_, an archaic spelling
        * Use Case: known value is _Franklin, Ohio_, but not yet identified as a township, city, or county
        * Use Case: Digging through 500 year-old archives, a researcher finds a record stating that a person of interest was the proprietor of an estate in an obscure jurisdiction whose location is not exactly known. Nevertheless, she wishes to record this information, with the possibility of adding additional knowledge about the jurisdiction as it may become available.
    * …represent [0..*] selected "normalized" versions of a place name from the complete set of normalized names associated with a place
        * Use Case: _West-Vlaanderen, Belgium_ as the normalized version of the original _West Vlaenderen_
        * Use Case: after further research, _Franklin, Ohio_ was determined to be a city in _Ross County_ and normalized as _Franklin, Ross, Ohio, United States_
        * Use Case: not all of the normalized versions of a place name are applicable to a given reference to that place, so need to reference the one(s) that is
    * …designate [0..1] a "standard" place as being this place
        * Use Case: _Franklin_ as defined by FamilySearch (placeId=975327)
        * Use Case: _West-Vlaanderen_ as defined by FamilySearch (placeId=1928602)
        * Use Case: A researcher finds a birth record for a distant ancestor and wishes to record that the ancestor was born in the place given on the record. The place is well-known, geolocated, and situated within the appropriate jurisdictional hierarchies.
        * Use Case: A birth certificate lists the place of birth as _Wien, Österreich_, but the Hungarian family bible lists the birth place as _Bécs, Ausztria_. The researcher realizes these are the same place: _Vienna, Austria_.
        * Use Case: A researcher finds a church record for _Diedenhofen, Elsaß-Lothringen, Germany_. The town no longer exists by this name, but is now _Thionville, Moselle, Lorraine, France_.

When describing a place, we must be able to…
* …represent the description as a conclusion (i.e., be able to associate notes, sources, etc. with a place)
    * Use Case: contributor wants to state sources, etc. used in describing this place
    * Use Case: Digging through 500 year-old archives, a researcher finds a record stating that a person of interest was the proprietor of an estate in an obscure jurisdiction whose location is not exactly known. Nevertheless, she wishes to record this information, with the possibility of adding additional knowledge about the jurisdiction as it may become available.
* …describe a place in terms of the one or more of the following attributes:
    * [0..*] name
        * Use Case: place known by more than one name during the time period being described (e.g., a place in _Washington_ for some period shared the names _Moses Lake_ and _Neppel_)
    * [0..1] type
        * Use Case: represent the type of a place (city, county, province, etc.)
    * [0..1] an applicable time frame
        * Use case: represent open-ended start, open-ended end, and finite time frames
    * [0..1] a geospatial representation
        * Use Case: representations known to be applicable include the following: a point, a [path](https://github.com/FamilySearch/gedcomx/issues/79#issuecomment-5111446), or regions (e.g., simple regions, regions with exclusions, [disjoint regions belonging to the same place entity](https://github.com/FamilySearch/gedcomx/issues/79#issuecomment-9918120))
    * [0..*] jurisdictional hierarchies to which it belongs
        * Use Case: represent a place belonging simultaneously to more than one jurisdictional hierarchy (e.g., both civil and ecclesiastical)
* …represent places as belonging to a jurisdictional hierarchy without requiring geospatial representations
    * Use Case: many users and/or systems do not provide geospatial representations of their place data
* …represent places as belonging to a jurisdictional hierarchy without requiring hierarchal data structure
    * Use Case: While there is interest in recording what is known about jurisdictional hierarchies, we know of no need to navigate those hierarchies as part of a GEDCOM X use case; also, when more than one hierarchy is associated with a place, specifying which hierarchy is applicable is not possible without additional model complexity.

We must be able to…
* …represent a place as a conclusion (i.e., be able to associate notes, sources, etc. with a place)
    * See https://github.com/FamilySearch/gedcomx/issues/79#issuecomment-3844073
    * Use Case: want to state sources, etc. used to identify this place
    * Use Case: Digging through 500 year-old archives, a researcher finds a record stating that a person of interest was the proprietor of an estate in an obscure jurisdiction whose location is not exactly known. Nevertheless, she wishes to record this information, with the possibility of adding additional knowledge about the jurisdiction as it may become available.
    * Use Case: A researcher has identified the name of the cemetery where a family member is buried.
* …associate [0..*] normalized name conclusions with a place
    * Use Case: A researcher records the birth place of an ancestor as _New Amsterdam_, which later was renamed to _New York_.
* …associate [0..*] place descriptions with a place
    * Use Case: representing ancestral farm holdings
    * Use Case: represent an address including the address in string form, including pin location
    * Use Case: A researcher has identified the name of the cemetery where a family member is buried.
    * Use Case: representing a city or county’s boundaries over time
    * Use Case: Istanbul changed to Constantinople
    * Use Case: represent changes in jurisdictional hierarchy
    * Use Case: represent a change in administration (type)
    * Use Case: represent a historical place (e.g., a ghost town with known start and end dates)
    * Use Case: represent a current place (applicable time frame is open-ended)
* …associate [0..*] events, facts, documents or other entities with a place
    * See https://github.com/FamilySearch/gedcomx/issues/79#issuecomment-3844073
* …represent places as belong to a jurisdictional hierarchy without requiring geospatial representations
    * Use Case: While there is interest in recording what is known about jurisdictional hierarchies, we know of no use cases for navigate those hierarchies as part of a GEDCOM X; also, when more than one hierarchy is associated with a place, specifying which hierarchy is applicable is not possible without additional model complexity.
* …recognize that a normalized place name does not necessarily reference a unique place
    * Use Case: _Franklin, Ohio_ could be a town in _Ross County_ or a county or one of several townships found in several counties in _Ohio_.
* …recognize that a place can have multiple names, based on culture, time, and context
    * Use Case: a place in _Washington_ for some period shared the names _Moses Lake_ and _Neppel_
    * Use Case: _Istanbul_ and _Constantinople_

Conclusional places should be able to…
* …stand as “standard” places relative to a given data set
    * Use Case: to allow a user-contributed place to be referenced by multiple facts / events

GEDCOM X should…
* … recommend geospatial representation standard
    * See https://github.com/FamilySearch/gedcomx/issues/79#issuecomment-3969702

The following seem to be outside the requirements for GEDCOM X:
* …recognize the distinction between a geolocation (aka., Geocode) and a Place ID
* …find the jurisdictions to which a given place belongs
    * Use Case: A researcher knows that a family lived in a particular town but nothing more. He wants to know which counties ever included that town so that he can know where to look for additional records.
* …represent hierarchies of places/jurisdictions
* …standardize the name of a place, based on jurisdictional hierarchy and language context

# Proposals

1. An initial proposal for representing place
    * [Proposal v1](https://github.com/FamilySearch/gedcomx/issues/79#issuecomment-9877110)
2. An alternative based on feedback was posted
    * [Alternate v1](https://github.com/FamilySearch/gedcomx/issues/79#issuecomment-9987430)
    * [Alternate v2](https://github.com/FamilySearch/gedcomx/issues/79#issuecomment-10121005)
3. After implementing _Alternate v2_ as part of this [pull request](https://github.com/FamilySearch/gedcomx/pull/79), we received additional feedback and revised the model
    * [De-normalization of Alternate v2](https://github.com/FamilySearch/gedcomx/pull/79#issuecomment-10424275)