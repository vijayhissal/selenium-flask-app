from flask import Flask, request

app = Flask(__name__)

@app.route('/', methods=['GET', 'POST'])
def register():
    if request.method == 'POST':
        name = request.form['name']
        email = request.form['email']

        if name == "" or email == "":
            return "Error: All fields required"
        else:
            return "Registration Successful"

    return '''
    <form method="post">
        Name: <input type="text" name="name"><br><br>
        Email: <input type="text" name="email"><br><br>
        <input type="submit" value="Register">
    </form>
    '''

if __name__ == '__main__':
    app.run(debug=True)

