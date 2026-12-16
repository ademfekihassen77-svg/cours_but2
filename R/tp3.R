a = 0
b = 1
n = 10

ma_fonction <- function(x) {
  x^2
}



rectangles_gauche <- function(f, a, b, n) {
  h <- (b - a) / n                     
  x <- seq(a, b - h, h)   
  aire <- h * sum(f(x))                
  return(aire)
}

rectangles_droite <- function(f, a, b, n) {
  h <- (b - a) / n                     
  x <- seq(a+h, b , h)   
  aire <- h * sum(f(x))                
  return(aire)
}

rectangles_mediane <- function(f, a, b, n) {
  h <- (b - a) / n 
  x1 <- seq(a+h, b , h) 
  x2 <- seq(a, b-h , h)   
  aire <- h * sum(f((x1+x2)/2))                
  return(aire)
}

trapeze <- function(f, a, b, n) {
  h <- (b - a) / n 
  x1 <- seq(a+h, b , h) 
  x2 <- seq(a, b-h , h)   
  aire <- h * sum(((f(x1)+f(x2))/2))                
  return(aire)
}


rectangles_gauche(ma_fonction, a, b , n )
rectangles_droite(ma_fonction, a, b , n )
rectangles_mediane(ma_fonction, a, b , n )

trapeze(ma_fonction, a, b , n )

simpson <- function(a, b, n, f){
  x1 = seq(a+h, b-h,h)
  x2 = seq(a+h/2, b-h/2, h)
  return ((h * f(a) + f(b) + 2 * sum(f(x1)) + 4 * sum(f(x2)))/6)
}

simpson(ma_fonction, a, b , n )

