# File Format - Alternate Proposal

This document is intended to provide an alternative to the [current proposal for the GEDCOM X file format](File Format).

### Issues With the Current Proposal

The current proposal to define the file format as an extension of the [[MIME|http://en.wikipedia.org/wiki/MIME]] standard
will impose inefficient reading and writing processes because MIME doesn't support efficient byte-offset indexes and selective
reading and writing of the file. The definition of a MIME message was designed for cases where a single process should
produce or consume the entire message linearly (i.e. line by line). If, for example, only a specific part of the document is
needed, a consumer of the document would have to parse the whole file, line by line, until that part is found. This design also
makes it difficult to split the file up into logical parts that can be processed concurrently or asynchronously by multiple
threads.

# The JAR Alternative

It is proposed that the GEDCOM X file format be an extension of the [JAR file format](http://docs.oracle.com/javase/7/docs/technotes/guides/jar/jar.html)
as defined and maintained by Oracle as an open standard for efficiently bundling and indexing a set of resources into a single file.
In addition to accommodating the requirements defined by the current GEDCOM X file format proposal, the jar file supports
efficient byte-offset indexes and selective reading and writing of the file. There is also a built-in mechanism for managing signatures
of the entries in the file, which could be used to ensure that a GEDCOM X file hasn't been modified since creation.

The jar file is also supported by a wide variety of tools and libraries for all platforms that have been developed by the community
and are available to use openly.

# The Specifics

### Main Attributes

todo: define a main attribute for identifying a "root person" in the file

todo: other specifics on other main attributes, including what the already-defined attributes mean in the context of a GEDCOM X file.

### Per-Entry Attributes

All entries in a GEDCOM X file _MUST_ have an associated `Content-Type` attribute for consumers of the file to identify how to parse the entry.

Entries in a GEDCOM X file _MAY_ specify a set of `Link` attributes that can be used to supply metadata about the entry without having to
parse the entry. See [[RDF Properties As Headers]] for details.

todo: other specifics on other per-entry attributes, including what the already-defined attributes mean in the context of a GEDCOM X file.

### Local Resource References

Entries in a GEDCOM X file must be able to use a URI to refer to other entries in the file. Entry names are to be parsed as URIs per the Jar
specification, and local references take the form of a relative URI that is to be resolved to an entry per
[RFC 3986 Section 5](http://tools.ietf.org/html/rfc3986#section-5).

todo: fill in more details about resource references.