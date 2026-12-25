
#let handout(
lab-title: context document.title,
course: [],
start-date: datetime.today(),
end-date: none,
due-date: none,
doc
) = {

set page("us-letter", margin: 1.2in)

set page(
  header: context {
    if counter(page).get().first() > 1 [#lab-title #h(1fr) #course #v(-2mm) #line(length: 100%)]
  },
  numbering: "1",
  footer: context align(center, [\- #counter(page).display("1") \-])
)

{
    set align(center)
    title()[#lab-title]
    [#course\ ]
    if end-date != none {
        [Week of #start-date.display("[month]/[day]/[year]") - #end-date.display("[month]/[day]/[year]")\ ]
    } else {
        [#start-date.display("[month repr:long] [day], [year]")\ ]
    }

    if due-date != none {
        [*Due Date*: #due-date.display("[month repr:long] [day], [year]")\ ]
    }
}
{
[\ ] * 2
}
doc
}

#let start-date = datetime(month: 1, day: 1, year: 2000)
#show: handout.with(
    lab-title: "Sample Lab",
    course: "Sample Course",
    start-date: datetime(month: 1, day: 1, year: 2000),
    due-date: start-date + duration(days: -1)
)

= Sample

#lorem(180)

#pagebreak()

= Submission

#lorem(30)