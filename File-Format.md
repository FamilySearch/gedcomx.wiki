# File Format

This document defines the specification for the GEDCOM X File Format.

A GEDCOM X file is a bundle of digital genealogical resources. Each resource may reference other resources
which may be located within the same file or may be located external to the file.

Perhaps the most familiar use of a GEDCOM X file is to bundle together conclusions about a pedigree. This
research is composed of a lot of different resources such as persons, relationships, citations and images.
The GEDCOM X File Format is designed to enable the bundling of all of these resources into a single file
and to specify how each resource may reference (or link to) other resources, whether those resources
are bundled in the same file or are located external to the file, such as in an online database.

The GEDCOM X File Format also specifies how genealogical data within the file can be digitally signed. A 
digital signature can be used to identify the provider of the data and to verify that the data was not 
modified since it was signed.

# JAR File

The GEDCOM X File Format is an extension to the [JAR file format](http://docs.oracle.com/javase/7/docs/technotes/guides/jar/jar.html)
as defined and maintained by Oracle. The JAR file format is, in turn, an extension of the [ZIP file format](http://en.wikipedia.org/wiki/ZIP_file_format).
This means that all valid GEDCOM X files are valid JAR files and valid ZIP files.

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
