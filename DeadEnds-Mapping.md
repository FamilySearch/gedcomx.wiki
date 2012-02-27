Introduction
------------

This document details how the [DeadEnds Model](http://www.bartonstreet.com/deadends/DeadEndsModelXML.pdf)
maps to GEDCOM X.

### Person Records

A DeadEnds Person Record is mapped to either a [person](http://www.gedcomx.org/model/gxc_Person.html) or a [persona](http://www.gedcomx.org/model/gxr_Persona.html)
depending on the context.

todo: more detail

### Event Records

A DeadEnds Event Record is mapped to either a [conclusion fact](http://www.gedcomx.org/model/gxc_Fact.html) or a [record fact](http://www.gedcomx.org/model/gxr_Fact.html)
depending on the context.

todo: more detail

### Source Records

There are lots of different types of sources. GEDCOM X does not define an explicit, generic definition of a source. The DeadEnds Source
Record can be mapped to an RDF Description. For more information, see [[RDF Integration]] the "Source References" in the
[[Developers Guide]].

todo: more detail

### Place Records

A DeadEnds Event Record is mapped to either a [conclusion place](http://www.gedcomx.org/model/gxc_Place.html) or a [record place](http://www.gedcomx.org/model/gxr_Place.html)
depending on the context.

todo: more detail

### Note Records

A DeadEnds Note Record is mapped to a [note](http://www.gedcomx.org/model/gx_Note.html).

todo: more detail

### Group Records

A DeadEnds Group Record is expressed by a set of [relationships](http://www.gedcomx.org/model/gxc_Relationship.html).

todo: more detail

### Entity Records

What's an "entity record", anyway?

### URL	Records

What's a "URL record", anyway?

### Attributes

DeadEnds attributes correspond to GEDCOM X extension elements. See the section on "Extensibility Support" in the [[Developers Guide]].

### Date Structures

A DeadEnds Date Structure is mapped to either a [conclusion date](http://www.gedcomx.org/model/gxc_Date.html) or a [record date](http://www.gedcomx.org/model/gxr_Date.html)
depending on the context.

todo: more detail

### Name Structures

A DeadEnds Name Structure is mapped to either a [conclusion name](http://www.gedcomx.org/model/gxc_Name.html) or a [record name](http://www.gedcomx.org/model/gxr_Name.html)
depending on the context.

todo: more detail
