
#let handout(
  lab-title: context document.title,
  lab-subtitle: none,
  course: [],
  start-date: datetime.today(),
  end-date: none,
  due-date: none,
  doc,
) = {
  set page("us-letter", margin: 1.2in)

  set page(
    header: context {
      if counter(page).get().first() > 1 [#lab-title #h(1fr) #course #v(-2mm) #line(length: 100%)]
    },
    numbering: "1",
    footer: context align(center, [\- #counter(page).display("1") \-]),
  )

  {
    set align(center)
    title()[#lab-title]
    if lab-subtitle != none [#text(lab-subtitle, weight: "semibold")\ \ ]
    [#course\ ]
    if end-date != none {
      [Week of #start-date.display("[month]/[day]/[year]") - #end-date.display("[month]/[day]/[year]")\ ]
    } else {
      [#start-date.display("[month repr:long] [day], [year]")\ ]
    }

    if due-date != none and type(due-date) == datetime and due-date.second() != none [*Due Date*: #due-date.display(
        "[weekday], [month repr:long] [day] at [hour repr:12]:[minute][period]",
      )\
    ] else if due-date != none and type(due-date) == datetime [*Due Date*: #due-date.display(
        "[weekday], [month repr:long] [day]",
      )\
    ] else if due-date != none [*Due Date*: #due-date]
  }
  {
    [\ ] * 2
  }
  doc
}

#show: handout.with(
  lab-title: "Sample Lab",
  course: "Sample Course",
  start-date: datetime(month: 1, day: 1, year: 2000),
  due-date: datetime(month: 1, day: 1, year: 2000, hour: 23, minute: 59, second: 0),
)

= Sample

#lorem(180)

#pagebreak()

= Submission

#lorem(30)
