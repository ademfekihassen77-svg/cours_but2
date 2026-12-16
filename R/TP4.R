x = c(1, -1)
a = 0
repetition = 100
b = numeric(repetition)

for (i in 1:repetition) {
  a <- a + sum(sample(x, 3, replace = TRUE))
  print(a)
  b[i] = a
  a = 0
}

print(b)
print(mean(b))