from openai import OpenAI

# Set OPENAI_API_KEY in your system/environment before running this file.
client = OpenAI()

conversation = []  # Short-term memory for this program run


def chat(user_message):
    conversation.append({
        "role": "user",
        "content": user_message
    })

    response = client.chat.completions.create(
        model="gpt-4o-mini",
        messages=conversation
    )

    reply = response.choices[0].message.content
    conversation.append({
        "role": "assistant",
        "content": reply
    })

    return reply


print(chat("My favourite colour is blue."))
print(chat("What is my favourite colour?"))