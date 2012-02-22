[Issue #79](https://github.com/FamilySearch/gedcomx/issues/79) has triggered an extended discussion on what sort of Place model would best meet the needs of the genealogical community. This page is intended as a spot to put use cases, requirements, and proposals with summaries of the arguments for and against. Hopefully it results in more focused discussion and, ultimately, a consensus on the best way to proceed.

# Use Cases
1. A researcher finds a birth record for a distant ancestor and wishes to record that the ancestor was born in the place given on the record. The place is well-known, geolocated, and situated within the appropriate jurisdictional hierarchies.
2. Digging through 500 year-old archives, a researcher finds a record stating that a person of interest was the proprietor of an estate in an obscure jurisdiction whose location is not exactly known. Nevertheless, she wishes to record this information, with the possibility of adding additional knowledge about the jurisdiction as it may become available.
3. A researcher knows that a family lived in a particular town but nothing more. He wants to know which counties ever included that town so that he can know where to look for additional records.


# Requirements
The GedcomX place model must be able to...

1. ...represent places as first-class entities (i.e. there is a cohesive Place class)
2. ...represent hierarchies of places/jurisdictions
3. ...associate a given place with a geolocated point(s?) or geolocated shape(s?)
4. ...keep original string representation alongside normalized model representation
5. ...find the jurisdictions to which a given place belongs
6. ...represent places as being within various jurisdictions even when the place's (or jurisdiction's?) geo-coordinates are not available
7. ...represent changes in jurisdictional boundaries over time



# Proposals
1. Current Place classes in record and conclusion models

**PRO:** already there. Meets requirements 1 (except that there are actually _two_ Place classes, but that's [another discussion](https://github.com/FamilySearch/gedcomx/issues/138)) and 4. 

**CON:** Fails to meet requirements 2 (even though there is the Place->PlacePart relationship, its lack of recursion seems to mean it can't represent hierarchies of arbitrary depth), 3, 5, 6, or 7. Does not integrate nicely with any existing place dataset of which I am aware.

2. Come up with a place model for GedcomX that is sufficiently complex to represent all 7 of the above requirements.

**PRO:** ???

**CON:** Would make GedcomX places quite complex. It seems that especially requirement 7 belongs in a separate database.

3. Allow the first-class place object to include an unstructured place name along with the structured data.

**PRO:** this is what some genealogy programs are doing already: allow the user to enter the place as unstructured text, and link it to a place structure with geo-coordinate information.

**CON:** If the genealogy software did not have access to a place database providing structured information about places (such as geo-coordinates), it would be tedious for the user to enter this information for each place by hand.