## Notice

This document is considered as a research note and does not necessarily reflect current thinking and decisions. It was preserved
for historical purposes.

# Date Model

This page is intended as a spot to put use cases, requirements, and proposals for solving the needs of modeling genealogical dates.

# Use Cases
1. A user needs to store dates with different levels of precision: "1872", "January 1873", and "February 12, 1868".
2. A user has collected a date from a non-Julian calendaring system, namely from the Hebrew calendar:"ט״ז בְּאֱלוּל תר״ג", or translated
   to "16th of Elul, 5603", which is equivalent to "11 September 1843".
3. A user needs to document the date range for his grandfather's mission: "July 18, 1927 - June 26, 1930".
4. A user has estimated the birth date of her ancestor: "about March 1896", and a death date of "before April 16, 1954".
5. A user has found a birth date for his ancestor in China, which in English would read: "Xin Si (19th) Day, Wu Shen (7th) Month, Ren Xu Year".
   - The Chinese luni-solar calendar system has a 60-year cycle. So **every** 60 years the year will be named the same.
   - This date is _ambiguous_ and is _recurring_: it could represent one of several dates, including: "September 12, 1862", "September 10, 1922", or "September 6, 1982".
   - This is similar to having the ambiguous date of "December 18", which has a 1-year recurrence.
6. A user finds a date in an Arabic document in which the year is given in Latin characters: "ولد في 1561". The year could be interpreted as 1651 or
   1561 because in Arabic the numerals may be written either left-to-right or right-to-left when using Latin numerals.
7. An online web application needs to display the normalized form of the date to a user based on the user's locale.

# Requirements

The GEDCOM X date model must be able to...

1. keep original string representation alongside normalized model representation
2. specify the level of precision. (I.e., don't store more precision than is declared.)
3. represent a date range
4. specify a modifier of the set {about, before, after}, yet be language-agnostic. Interpretation of "about" range need not be specified in GEDCOM X,
   but implies a different degree of precision depending on the date provided.
5. support dates from other calendaring systems within the original string.
6. support dates prior to 1582 (Gregorian), and Chinese and Jewish dates long before the year 1 B.C. (Julian).

# Proposal

The requirements above align well with the [_Dublin Core Date and Time Requirements_](http://dublincore.org/datewiki/DateRequirements). DCMI does **not**
provide a recommended implementation (yet), but suggests following the [ISO 8601](http://dotat.at/tmp/ISO_8601-2004_E.pdf) standard or W3C's _profile_
of [ISO8601](http://dotat.at/tmp/ISO_8601-2004_E.pdf). DCMI does suggest a format for open-ended date ranges which adheres to neither specification.
The following proposal gleans concepts and syntax from both of these sources:

1. Furnish a new specification for genealogical dates.
  1. Leverage the work that is done by ISO 8601, including it's enhancements which support dates, date ranges (duration), and level of precision.
  2. Adopt the _Dublin Core_ representation for open-ended date ranges.
    1. The syntax proposed would be interpreted differently by ISO 8601, so is **not** 8601 compliant.
  3. Extend the syntax to indicate an _approximate_ date.
    1. The implied precision of an approximate date is subjective. Utilizing an _approximation_ tag without a range value leaves the interpretation to the consumer.
    2. Neither specification describes how this should be done, but DCMI also declares it as a requirement.
  4. Specify how the standard form of the date is to be identified by a URI.

## Notes

- Dates are **always** represented in the Gregorian calendar.
- In order to represent dates before the year 1 AD, **four digits** for the year will be used, with a required _+_ or _-_ sign preceding it: ±YYYY
- The ISO 8601 extended format is recommended, but not required
    - Basic format: ±YYYYMMDDTHHMMSS[**Z**]
    - Extended format: ±YYYY-MM-DD**T**HH:MM:SS[**Z**]
- A single instance is represented with units up to, and including the unit of precision.
    - Truncate the portions of the date format below the units of precision. (To specify the date February 1706: +01706-02)
    - All units coarser than the units of precision **must** be present. (There **is** no representation for the date February 16 as a single date.)
- A _duration_ is represented using the format: P[n]Y[n]M[n]DT[n]H[n]M[n]S or P[n]W
    - P is the duration designator (historically called "period") placed at the start of the duration representation.
    - Y is the year designator that follows the value for the number of years.
    - M is the month designator that follows the value for the number of months.
    - W is the week designator that follows the value for the number of weeks.
    - D is the day designator that follows the value for the number of days.
    - T is the time designator that precedes the time components of the representation.
    - H is the hour designator that follows the value for the number of hours.
    - M is the minute designator that follows the value for the number of minutes.
    - S is the second designator that follows the value for the number of seconds.
    - Unused units may be omitted; Use "P1M" to state 1 month, and "PTM" to state 1 minute.
- A _date range_ includes two components: a _date_ and either another _date_ or a _duration_. A _solidus_ (forward slash, "/") delimits the components
    - Specify start and end dates: &lt;start&gt;/&lt;end&gt;
    - Specify start and duration: &lt;start&gt;/&lt;duration&gt;
    - Specify duration and end: &lt;duration&gt;/&lt;end&gt;
    - Specify _before_ a date: /&lt;end&gt;
    - Specify _after_ a date: &lt;start&gt;/
- A _recurring time interval_ is a _date range_ preceded by **R[n]/**, where _n_ is the number of cycles to repeat. (If no value is present, it represents a continuing recurrence.)
- _ABOUT_ is indicated by preceding the _date_ with **A/**.
    - No _duration_ is allowed with an approximated date.

#### Comments

- Alternative values (such as "June or July 1634") are not supported in this model: two separate dates would be expected.

# Anticipated Model Changes

No changes are anticipated to the GEDCOM X `Date` data type. The `Date` data type has properties for the original string and a formalized value which is flexible
enough to carry both the standardized date and it's locale-specific normalization, presuming the standardized value of the date can be identified by a URI.
