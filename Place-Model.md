[Issue #79](https://github.com/FamilySearch/gedcomx/issues/79) has triggered an extended discussion on what sort of Place model would best meet the needs of the genealogical community. This page is intended as a spot to put use cases, requirements, and proposals with summaries of the arguments for and against. Hopefully it results in more focused discussion and, ultimately, a consensus on the best way to proceed.

# Use Cases
1. A researcher finds a birth record for a distant ancestor and wishes to record that the ancestor was born in the place given on the record. The place is well-known, geolocated, and situated within the appropriate jurisdictional hierarchies.
2. Digging through 500 year-old archives, a researcher finds a record stating that a person of interest was the proprietor of an estate in an obscure jurisdiction whose location is not exactly known. Nevertheless, she wishes to record this information, with the possibility of adding additional knowledge about the jurisdiction as it may become available.
3. A researcher knows that a family lived in a particular town but nothing more. He wants to know which counties ever included that town so that he can know where to look for additional records.
4. A researcher has identified the name of the cemetery where a family member is buried.
5. A researcher has found an entry for a child who was stillborn in a particular village. However, the researcher knows that in some countries _stillborn_ means that the child could have died days or weeks after birth. So, identifying the country is considered paramount.
6. A researcher records the birth place of an ancestor as _New Amsterdam_, which later was renamed to _New York_.
7. A birth certificate lists the place of birth as _Wien, Österreich_, but the Hungarian family bible lists the birth place as _Bécs, Ausztria_. The researcher realizes these are the same place: _Vienna, Austria_.
8. A researcher finds a church record for _Diedenhofen, Elsaß-Lothringen, Germany_. The town no longer exists by this name, but is now _Thionville, Moselle, Lorraine, France_.

# Requirements
The GedcomX place model must be able to...

1. ...represent places as first-class entities (i.e. there is a cohesive Place class)
2. ...represent hierarchies of places/jurisdictions
3. ...standardize the name of the place, based on jurisdictional hierarchy
4. ...associate a given place with a geolocated point(s?) or geolocated shape(s?)
5. ...keep original string representation alongside normalized model representation
6. ...find the jurisdictions to which a given place belongs
7. ...represent places as being within various jurisdictions even when the place's (or jurisdiction's?) geo-coordinates are not available
8. ...represent changes in jurisdictional boundaries over time
9. ...recognize the distinction between a geolocation (aka., Geocode) and a Place ID
10. ...represent the hierarchical place in a culture-specific manner
11. ...recognize that a standardized name is not necessarily unique
12. ...recognize that a place can have multiple names, based on culture, time, and context


# Proposals
### 1. Current Place classes in record and conclusion models

**PRO:** already there. Meets requirements 1 (except that there are actually _two_ Place classes, but that's [another discussion](https://github.com/FamilySearch/gedcomx/issues/138)) and 4. 

**CON:** Fails to meet requirements 2 (even though there is the Place->PlacePart relationship, its lack of recursion seems to mean it can't represent hierarchies of arbitrary depth), 3, 5, 6, or 7. Does not integrate nicely with any existing place dataset of which I am aware.

**comments:**

* Lack of recursion is a show-stopper IMO.  Isn't there a way to change the Place class to allow for a simple array of place parts? (DallanQ)

### 2. Come up with a place model for GedcomX that is sufficiently complex to represent all of the above requirements.

**PRO:** ???

**CON:** Would make GedcomX places quite complex. It seems that requirements 8 and 12 especially belong in a separate database.
