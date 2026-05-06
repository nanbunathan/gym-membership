package gym;

import java.util.*;

class Membership {
    /*
        Data for managing a gym membership, and methods which staff can
        use to perform any queries or updates.
    */
    public List<Member> members;
    public Map<Integer, List<Workout>> workoutDataMap = new HashMap<>();

    public Membership() {
        members = new ArrayList<>();
    }

    public void addMember(Member member) {
        members.add(member);
    }

    public void updateMembership(int memberId, MembershipStatus membershipStatus) {
        for (Member member : members) {
            if (member.memberId == memberId) {
                member.membershipStatus = membershipStatus;
                break;
            }
        }
    }

    public MembershipStatistics getMembershipStatistics() {
        int totalMembers = members.size();
        int totalPaidMembers = 0;
        for (Member member : members) {
            //Added SILVER to the paid members as well since they are also paying for the gym membership
            if (member.membershipStatus == MembershipStatus.GOLD || member.membershipStatus == MembershipStatus.SILVER) {
                totalPaidMembers++;
            }
        }
        double conversionRate = (totalPaidMembers / (double) totalMembers) * 100.0;
        return new MembershipStatistics(totalMembers, totalPaidMembers, conversionRate);
    }

    public void addWorkout(int id, Workout workout) {
        for (Member member : members) {
            if (member.memberId == id) {
                List<Workout> tempWork = workoutDataMap.get(id);
                if (tempWork == null) {
                    tempWork = new ArrayList<>();
                }
                tempWork.add(workout);
                workoutDataMap.put(id, tempWork);
            }
        }
    }

    public Map<Integer, Double> getAverageWorkoutDurations() {
        Map<Integer, Double> averageDurations = new HashMap<>();
        for (Member member : members) {
            List<Workout> workouts = workoutDataMap.get(member.memberId);
            int totalDuration = 0;
            if (null != workouts && workouts.size() > 0) {
                for (Workout work : workouts) {
                    int duration = work.getEndTime() - work.getStartTime();
                    totalDuration = totalDuration + duration;
                }
                double average = (double) totalDuration / workouts.size();
                averageDurations.put(member.memberId, average);
            }
        }
        return averageDurations;
    }
}
