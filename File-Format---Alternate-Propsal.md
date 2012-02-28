# File Format - Alternate Proposal

This document is intended to provide an alternative to the [current GEDCOM X file format proposal](File Format).

### Issues With the Current Proposal

* doesn't support efficient byte-offset indexes and selective reading of the file (see https://github.com/FamilySearch/gedcomx/issues/140)
* etc.

# The JAR Alternative

It is proposed that we use the [JAR file format from Java SE 7](http://docs.oracle.com/javase/7/docs/technotes/guides/jar/jar.html).

todo: specifics on how to use the manifest "main attributes", including which ones are valid and what they mean in the context of a GEDCOMX file.

todo: specifics on how to use the "per-entry attributes", including which ones are valid (Content-Type especially) and what they mean in the context of a GEDCOMX file.

todo: specifics on how entries refer to other entries. What does the URI look like? probably something like `jar:/path/to/entry`?

todo: research and document the level of API support for the necessary JAR operations in various languages (Java, Python, Ruby, C++, etc) and contrast with support for the other proposal(s)

todo: licensing considerations. Is Oracle gonna sick their lawyers at us or is the jar format open enough to be reused here?