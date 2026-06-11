INSERT INTO book
(
title,
author,
description,
price,
stock,
image_url,
category_id,
publisher_id
)
VALUES

(
'Spring Boot in Action',
'Craig Walls',
'Spring Boot fundamentals',
699,
100,
'/assets/books/spring.jpg',
1,
1
),

(
'Kubernetes Up and Running',
'Burns',
'Kubernetes guide',
899,
100,
'/assets/books/k8s.jpg',
3,
1
),

(
'Generative AI',
'IBM',
'Enterprise AI patterns',
1099,
100,
'/assets/books/ai.jpg',
4,
5
),

(
'Docker Deep Dive',
'Nigel Poulton',
'Docker concepts',
799,
100,
'/assets/books/docker.jpg',
3,
2
),

(
'Python for Data Science',
'Jake VanderPlas',
'Data Science fundamentals',
999,
100,
'/assets/books/python.jpg',
5,
1
);