package com.hapifyme.api.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class UserProfile {

    private User user;
    private UserProfile data;

    public UserProfile() {
    }

    public User getUser() {
        return data != null ? data.getUser() : user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public UserProfile getData() {
        return data;
    }

    public void setData(UserProfile data) {
        this.data = data;
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class User {

        private int id;
        private String username;

        @JsonProperty("first_name")
        private String firstName;

        @JsonProperty("last_name")
        private String lastName;

        private String email;

        @JsonProperty("profile_pic")
        private String profilePic;

        @JsonProperty("num_posts")
        private int numPosts;

        @JsonProperty("num_likes")
        private int numLikes;

        @JsonProperty("friends_count")
        private int friendsCount;

        private Counts counts;

        public User() {
        }

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }

        public String getUsername() {
            return username;
        }

        public void setUsername(String username) {
            this.username = username;
        }

        public String getFirstName() {
            return firstName;
        }

        public void setFirstName(String firstName) {
            this.firstName = firstName;
        }

        public String getLastName() {
            return lastName;
        }

        public void setLastName(String lastName) {
            this.lastName = lastName;
        }

        public String getEmail() {
            return email;
        }

        public void setEmail(String email) {
            this.email = email;
        }

        public String getProfilePic() {
            return profilePic;
        }

        public void setProfilePic(String profilePic) {
            this.profilePic = profilePic;
        }

        public int getNumPosts() {
            return numPosts;
        }

        public void setNumPosts(int numPosts) {
            this.numPosts = numPosts;
        }

        public int getNumLikes() {
            return numLikes;
        }

        public void setNumLikes(int numLikes) {
            this.numLikes = numLikes;
        }

        public int getFriendsCount() {
            return friendsCount;
        }

        public void setFriendsCount(int friendsCount) {
            this.friendsCount = friendsCount;
        }

        public Counts getCounts() {
            return counts;
        }

        public void setCounts(Counts counts) {
            this.counts = counts;
        }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Counts {

        @JsonProperty("unread_messages")
        private int unreadMessages;

        @JsonProperty("unread_notifications")
        private int unreadNotifications;

        @JsonProperty("pending_requests")
        private int pendingRequests;

        public Counts() {
        }

        public int getUnreadMessages() {
            return unreadMessages;
        }

        public void setUnreadMessages(int unreadMessages) {
            this.unreadMessages = unreadMessages;
        }

        public int getUnreadNotifications() {
            return unreadNotifications;
        }

        public void setUnreadNotifications(int unreadNotifications) {
            this.unreadNotifications = unreadNotifications;
        }

        public int getPendingRequests() {
            return pendingRequests;
        }

        public void setPendingRequests(int pendingRequests) {
            this.pendingRequests = pendingRequests;
        }
    }
}