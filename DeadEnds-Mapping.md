Introduction
------------

This document details how the [DeadEnds Model](http://www.bartonstreet.com/deadends/DeadEndsModelXML.pdf)
maps to GEDCOM X.

### Person Records

A DeadEnds Person Record is mapped to either a [person](namespaces/gxc_Person.html) or a [persona](namespaces/gxr_Persona.html)
depending on the context.

todo: more detail

### Event Records

A DeadEnds Event Record is mapped to either a [conclusion event](namespaces/gxc_Event.html) or a [record event](namespaces/gxr_Event.html)
depending on the context.

todo: more detail

### Source Records

There are lots of different types of sources. GEDCOM X does not define an explicit, generic definition of a source. The DeadEnds Source
Record can be mapped to an RDF Description. For more information, see [[RDF Integration]] the "Source References" in the
[[Developers Guide]].

todo: more detail

### Place Records

A DeadEnds Event Record is mapped to either a [conclusion place](namespaces/gxc_Place.html) or a [record place](namespaces/gxr_Place.html)
depending on the context.

todo: more detail

### Note Records

A DeadEnds Note Record is mapped to a [note](namespaces/gx_Note.html).

todo: more detail

### Group Records

A DeadEnds Note Record is mapped to a [family](namespaces/gxc_Family.html) or is expressed by a set of
[relationships](namespaces/gxc_Relationship.html).

todo: more detail

### Entity Records

What's an "entity record", anyway?

### URL	Records

What's a "URL record", anyway?

### Attributes

DeadEnds attributes correspond to GEDCOM X extension elements. See the section on "Extensibility Support" in the [[Developers Guide]].

### Date Structures

A DeadEnds Date Structure is mapped to either a [conclusion date](namespaces/gxc_Date.html) or a [record date](namespaces/gxr_Date.html)
depending on the context.

todo: more detail

### Name Structures

A DeadEnds Name Structure is mapped to either a [conclusion name](namespaces/gxc_Name.html) or a [record name](namespaces/gxr_Name.html)
depending on the context.

todo: more detail
