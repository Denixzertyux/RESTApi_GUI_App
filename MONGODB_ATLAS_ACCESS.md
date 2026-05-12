# How to Give Your Friend MongoDB Atlas Access (Without Sharing Your Google Account)

## Option 1: Add as Project Member (Recommended)

This allows your friend to log in with their own MongoDB Atlas account and access your project.

### Steps:

1. **Your Friend Creates a MongoDB Atlas Account:**
   - Go to https://cloud.mongodb.com
   - Click "Sign Up" or "Try Free"
   - They can sign up with their own email (doesn't need Google)
   - Complete the account setup

2. **You Add Them as a Project Member:**
   - Log into MongoDB Atlas with your Google account
   - Click on your **Project** name (top left, usually says "Project 0" or your project name)
   - Click **"Access Manager"** or **"Project Settings"**
   - Go to **"Project Access"** tab
   - Click **"Invite User"** or **"Add User"**
   - Enter your friend's **email address** (the one they used to sign up)
   - Select their **role**:
     - **"Project Owner"** - Full access (can delete everything - use carefully!)
     - **"Project Member"** - Can manage clusters, users, etc. (recommended)
     - **"Project Read Only"** - Can only view, not make changes
   - Click **"Add User"** or **"Invite"**

3. **Your Friend Accepts the Invitation:**
   - They'll receive an email invitation
   - They click the link and log in with their MongoDB Atlas account
   - They now have access to your project!

### What Your Friend Can Do:
- View and manage the database clusters
- Create/manage database users
- View database collections and data
- Manage network access (IP whitelisting)
- Everything except delete the project (unless you give them Owner role)

---

## Option 2: Create a Separate Database User (Already Done)

You already have a database user (`denis`) in the connection string. If you want to create a separate database user for your friend:

1. **Log into MongoDB Atlas**
2. Go to **"Database Access"** (left sidebar)
3. Click **"Add New Database User"**
4. Create a new user:
   - Username: e.g., `friend_user`
   - Password: Create a strong password
   - Privileges: "Read and write to any database" or specific to `hospital_db`
5. Click **"Add User"**
6. Share the new connection string with your friend:
   ```
   mongodb+srv://friend_user:password@hospitaldb.ipjwjfs.mongodb.net/hospital_db?retryWrites=true&w=majority&appName=demo
   ```

**Note:** This only gives database access, not project management access.

---

## Option 3: Organization Member (For Multiple Projects)

If you want to give access to your entire organization (all projects):

1. Click on your **Organization** name (top left)
2. Go to **"Access Manager"** → **"Organization Access"**
3. Click **"Invite User"**
4. Enter their email and select role
5. They accept the invitation

---

## Recommended Approach

**For Development/Testing:**
- Use **Option 1** (Project Member) - Your friend can manage everything they need
- Keep the existing database user credentials in `application.properties`
- Or create a new database user (Option 2) if you want separate credentials

**For Production:**
- Create separate database users for each application/environment
- Use least privilege principle
- Don't share project owner access

---

## Quick Summary

✅ **Best Option:** Add your friend as a **Project Member** (Option 1)
- They use their own MongoDB Atlas account
- They can manage the project
- You don't share your Google account
- They can create their own database users if needed

The connection string in `application.properties` will work for both of you, or you can create separate database users for each person.
