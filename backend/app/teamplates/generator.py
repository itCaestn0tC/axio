import random

def limit_linear_template():
    m = random.randint(1, 5)
    a = random.randint(1, 5)
    b = random.randint(-5, 5)
    L = m*a + b

    return {
        "statement": f"Tendsto (fun x => {m} * x + {b}) (𝓝 {a}) (𝓝 {L})",
        "parameters": {"m": m, "a": a, "b": b}
    }
