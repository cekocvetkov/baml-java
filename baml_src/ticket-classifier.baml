client<llm> LocalOllama {
  provider "openai-generic"
  options {
    base_url "http://localhost:11434/v1"
    model "gemma3:latest"
  }
}

enum Category {
  Billing
  Technical
  Account
  Other
}

enum Urgency {
  Low
  Medium
  High
}

class Ticket {
  category Category
  urgency Urgency
  summary string
}

function ClassifyTicket(message: string) -> Ticket {
  client LocalOllama
  prompt #"""
  You are a customer support ticket assistant.  
  Given the customer's message, classify it into:
  - category: Billing, Technical, Account, or Other
  - urgency: Low, Medium, or High
  - summary: A short 1-sentence summary of the issue.

  Message:
  {{ message }}

  {{ctx.output_format}}
  """#
}

test TestName {
  functions [ClassifyTicket]
  args {
    message #"
      Hi, I was charged twice for my monthly subscription this morning. 
      Can you please refund the extra charge ASAP? 
      I'm worried this might happen again.
    "#
  }
}