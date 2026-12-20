package com.lite.myfirstapp.viewmodel

import android.content.Context
import android.widget.Toast
import androidx.navigation.NavHostController
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase
import com.lite.myfirstapp.models.User
import com.lite.myfirstapp.navigation.ROUTE_ADMIN_DASHBOARD
import com.lite.myfirstapp.navigation.ROUTE_LOGIN
import com.lite.myfirstapp.navigation.ROUTE_REGISTER
import com.lite.myfirstapp.navigation.ROUTE_USER_DASHBOARD

class AuthViewModel(var navController: NavHostController,var context: Context) {
    var mAuth= FirebaseAuth.getInstance()
    //register new users and login users
    fun register(fullname:String,email:String,password:String,confirmpassword:String) {
        //validation
        if (email.isBlank() ||password.isBlank() ||confirmpassword.isBlank()) {
            Toast.makeText(context,"email and password cannot be blank",Toast.LENGTH_LONG).show()
            return
        }
        else if (password!=confirmpassword) {
            Toast.makeText(context,"Password and confirm password do not match", Toast.LENGTH_LONG).show()
        }
        else {
            //
            mAuth.createUserWithEmailAndPassword(email,password).addOnCompleteListener{
                if(it.isSuccessful) {
                    val userData = User(fullname, email, password, mAuth.currentUser!!.uid, "user")
                    //save user data in real time database
                    val realDef = FirebaseDatabase.getInstance().getReference()
                        .child("Users/" + mAuth.currentUser!!.uid)
                    realDef.setValue(userData).addOnCompleteListener {
                        if (it.isSuccessful) {
                            Toast.makeText(
                                context,"User registered successfully",
                                Toast.LENGTH_LONG
                            ).show()
                            navController.navigate(ROUTE_LOGIN)
                        } else {
                            Toast.makeText(
                                context,
                                "${it.exception!!.message}",
                                Toast.LENGTH_LONG
                            ).show()
                            navController.navigate(ROUTE_REGISTER)
                        }
                    }
                }
                else{
                    navController.navigate(ROUTE_REGISTER)
                    }

                }
            }
        }

        fun login(email: String, password: String) {
            if (email.isBlank() || password.isBlank()) {
                Toast.makeText(context, "Email and password cannot be blank", Toast.LENGTH_LONG).show()
                return
            }

            mAuth.signInWithEmailAndPassword(email, password).addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    val userId = mAuth.currentUser?.uid

                    // fetch user role
                    FirebaseDatabase.getInstance().reference
                        .child("Users")
                        .child(userId!!)
                        .get()
                        .addOnSuccessListener { snapshot ->
                            val role = snapshot.child("role").value.toString()


                            if (role == "admin") {
                                navController.navigate(ROUTE_ADMIN_DASHBOARD)
                                }
                             else {
                                navController.navigate(ROUTE_USER_DASHBOARD)
                            }
                        }
                        .addOnFailureListener {
                            Toast.makeText(context, "Could not load user role", Toast.LENGTH_LONG).show()
                        }
                } else {
                    val errorMessage = task.exception?.message ?: "Login failed"
                    Toast.makeText(context, errorMessage, Toast.LENGTH_LONG).show()
                }
            }
        }
    //sign out function
    fun SignOut() {
        mAuth.signOut()
        navController.navigate(ROUTE_LOGIN) {popUpTo(0)}

    }
}