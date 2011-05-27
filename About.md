A Long Time Coming
------------------

A lot of things have evolved with genealogical technology since the original GEDCOM format
was specified. Genealogical applications aren't just about making conclusions anymore. Indeed,
a much more sound research philosophy focuses more on records and evidence than it does
on making conclusions. Furthermore, with the advent of powerful search engines, sofware as a
service offerings, and social networking applications, the legacy GEDCOM model just isn't
going to cut it anymore.

Up through 2010, FamilySearch (who owns the GEDCOM trademark and governs the standard) had been
busy with other important things (like online access to their huge collection of records). But
around 2010 a lot of notable events (including the sprouting of some impressive standardization
efforts) came together to raise the priority of a new GEDCOM. By the end of
[[RootsTech|http://rootstech.org/]] 2011, it became clear that the community needed
something new...


Project Scope
-------------

GEDOCM X has a much broader scope than did legacy GEDCOM. The scope of legacy GEDCOM was primarily
limited to allowing users to make conclusions about genealogical information, and provided only
superficial support for citing evidence and sources. Legacy GEDCOM was primarily designed to be saved as
a file to the hard drive of an isolated desktop computer and never considered the needs of other data
providers, like an online web application.

GEDCOM X is designed to continue to meet the requirements accounted by legacy GEDCOM. This means GEDCOM X
will provide support for genealogical conclusion data and a file format. But GEDCOM X expands on the original
scope of legacy GEDCOM to provide support for concepts such as:

* indexed record data
* sources and citations
* search results
* images, audio, and video
* change history
* attribution
* long-term persistent identifiers
* genealogical metadata
* genealogical [[microformats|http://en.wikipedia.org/wiki/Microformats]] and semantic markup for web pages
* etc.

The scope of GEDCOM X also includes support for standardization of the _operations_ that can be used to work
with genealogically relevant data. These interfaces are based on [[the same principles that made the World
Wide Web a success|http://en.wikipedia.org/wiki/Representational_State_Transfer]] and provide a industry-standard
way to do things like:

* search for data in a repository
* modify conclusions in an online pedigree
* link to online records
* supply genealogical metadata for an online artifact
* etc.

And it doesn't stop there. We can imagine other things that would fall within the scope of GEDCOM X. And we
anticipate discovering things that we don't imagine. Yet.

GEDCOM X Profiles
-----------------

Not everybody is interested in the entire scope of GEDCOM X. So the GEDCOM X standard
is divided into distinct components called "profiles". Each profile is designed to meet the needs
of a well-defined set of related requirements.

For example, record data is defined by the _GEDCOM X Record Profile_, conclusion data is defined
by the _GEDCOM X Conclusion Profile_, and search data is defined by the _GEDCOM X Search Profile_.
By breaking the standard into separate profiles, GEDCOM X is aligned with the principle of
[[separation of concerns|http://en.wikipedia.org/wiki/Separation_of_concerns]] that is critical to the
sustainability of a complex system.

Here are some of the standard GEDCOM X profiles:

### Source Profile ###

The source profile specifies the model for defining genealogical sources and how to reference them.

### Record Profile ###

The record profile specifies the model for indexed record data.

### Conclusion Profile ###

The conclusion profile specifies the model for conclusion data.

### ID Profile ###

The id profile defines how to apply long-term, persistent identifiers to genealogical data.

### Metadata Profile ###

The metadata profile defines how to model "data about genealogical data". This includes concepts such as when the
data was created, who published the data, and how to cite the data. The metadata profile also defines the
standard way to apply semantic markup of genealogical data to Web pages.

### Attribution Profile ###

The attribution profile defines how to account for who contributed the data and why (i.e. the proof statement).

### Search Profile ###

The search profile defines how data is formatted into the form of search results.

### WWW Profile(s) ###

The WWW profiles define how to expose genealogical data on the World Wide Web. Certain profiles have their own
associated WWW profile, e.g. the _record WWW profile_ and the _conclusion WWW profile_.

Here for the Long Term
----------------------

GEDCOM X is designed for the long-term. Through [[solid design principles|http://en.wikipedia.org/wiki/Solid_%28object-oriented_design%29]]
and active [[community support|Community]], GEDCOM X is the standard mechanism to estalish a rich and collaborative
environment for the noble work of genealogical research.

Welcome!