Hello!

This project was created in order to sort numbers in a way to create a picture.
The overall logic is any number greater than 5 will get assigned the character 'X', while numbers lower than 5 will be left "empty"
or ' '. 
The main obstacle in this was creating an array in a way that was rectangular. The data set helped determine the number of rows and
columns. The first four digits determined the number of rows and columns. As an example 0506 would mean there were 5 rows and 6
columns. 
The second obstacle was getting an array of integers to an array of characters. To solve this I included a buffer, an array of
booleans, to smooth the transition. From my array of integers I would compare them to the number 5. If they were above 5 they were 
set to equal true, false if otherwise. From here I transitioned from a boolean array to a character array. If the variable was true
it got assigned 'X', and otherwise an ' '.
