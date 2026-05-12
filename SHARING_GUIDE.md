# Guide: Sharing Project and MongoDB Atlas Access

## Part 1: Sharing the Project with Your Friend

### Option 1: Using Git (Recommended - Best for Collaboration)

1. **Create a Git Repository:**
   ```bash
   cd /home/denis/IdeaProjects/demo
   git init
   git add .
   git commit -m "Initial commit - Hospital Management System backend"
   ```

2. **Push to GitHub/GitLab/Bitbucket:**
   - Create a new repository on GitHub/GitLab
   - Add the remote and push:
   ```bash
   git remote add origin <your-repo-url>
   git branch -M main
   git push -u origin main
   ```

3. **Share the repository URL** with your friend

### Option 2: Create a Zip File (Quick Method)

1. **Create a zip file (excluding build files only):**
   ```bash
   cd /home/denis/IdeaProjects/demo
   # Create zip excluding target and IDE files
   zip -r hospital-backend.zip . -x "target/*" ".idea/*" "*.iml" ".git/*"
   ```

2. **Send the zip file** to your friend via email, cloud storage, etc.

3. **Note:** The `application.properties` file with MongoDB credentials is included, so your friend can run it immediately!

### Option 3: Using Cloud Storage
- Upload the project folder (excluding `target/`, `.idea/`, and `application.properties`) to:
  - Google Drive
  - Dropbox
  - OneDrive
  - Or any file sharing service

---

## Part 2: MongoDB Atlas Access Setup

### Option A: Add Your Friend as Project Member (Recommended - No Account Sharing)

**Best way:** Add your friend as a project member so they can use their own MongoDB Atlas account.

See **`MONGODB_ATLAS_ACCESS.md`** for detailed instructions.

**Quick steps:**
1. Your friend creates a free MongoDB Atlas account at https://cloud.mongodb.com
2. You add them as a Project Member:
   - Go to Project → Access Manager → Project Access
   - Click "Invite User" → Enter their email → Select "Project Member" role
3. They accept the invitation email
4. Done! They can now manage the project with their own account

### Option B: Just Share Database Access (Current Setup)

If you're just sharing the connection string (credentials in `application.properties`):

**Step 1: Add IP Address to Whitelist (REQUIRED)**

1. **Log into MongoDB Atlas:**
   - Go to https://cloud.mongodb.com
   - Sign in with your account

2. **Navigate to Network Access:**
   - Click "Network Access" in the left sidebar
   - Click "Add IP Address"

3. **Add Your Friend's IP:**
   - **Option A:** Ask your friend for their IP address and add it manually
   - **Option B:** Click "Allow Access from Anywhere" (0.0.0.0/0) - **Easiest for development/testing**
   - Click "Confirm"

**Step 2: Verify Database User Permissions**

1. **Check Database Access:**
   - Click "Database Access" in the left sidebar
   - Find the user `denis` (or the user in your connection string)
   - Make sure it has "Read and write to any database" or at least access to `hospital_db`

### That's it!
The credentials are already in `application.properties`, so your friend just needs:
1. The project files
2. Their IP whitelisted (or allow from anywhere)

---

## Part 3: What Your Friend Needs to Do

1. **Receive the project** (via Git, zip, or cloud storage)

2. **Build and run:**
   ```bash
   ./mvnw clean install
   ./mvnw spring-boot:run
   ```

3. **Test the connection:**
   ```bash
   curl http://localhost:8080/api/patients
   ```

That's it! The MongoDB connection is already configured in `application.properties`.

---

## Quick Checklist

Before sharing:
- [x] MongoDB credentials are in `application.properties` (ready to share)
- [ ] Add your friend's IP to MongoDB Atlas Network Access whitelist (or allow from anywhere)
- [ ] Verify the database user has proper permissions
- [ ] Share the project (Git, zip, or cloud storage)
- [ ] Tell your friend to check `QUICK_START.md` for setup instructions
