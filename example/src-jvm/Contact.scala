package ex

import md.Markdown

object Contact {
  val content = Markdown.^
    <# "Contact Us"
    < "We'd love to hear from you! Get in touch with the TODO App development team."
    <## "Get in Touch"
    <* "Email: support@todoapp.example.com"
    <* "GitHub: github.com/virtual-architect/tagless"
    <* "Twitter: @todoapp"
    <## "Support"
    < "For technical support or bug reports, please open an issue on our GitHub repository."
    <## "Contributing"
    < "Interested in contributing to the project? Check out our contribution guidelines on GitHub."
    <## "Office Hours"
    < "Our team is available for questions:"
    <-- "Monday - Friday: 9:00 AM - 5:00 PM EST"
    <-- "Weekend: Limited support via email"

}
