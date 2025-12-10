package org.example.Comparator;

import org.apache.commons.lang3.StringUtils;
import org.example.University;

public class UniversityMainProfileComparator implements UniversityComparator {
    @Override
    public int compare(University u1, University u2) {
        if (null == u1.getMainProfile()) {
            return 1;
        } else if (null == u2.getMainProfile()) {
            return -1;
        }
        return StringUtils.compare(u1.getMainProfile().name(), u2.getMainProfile().name());
    }
}
