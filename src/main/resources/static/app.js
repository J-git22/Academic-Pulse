document.addEventListener('DOMContentLoaded', () => {
    loadDashboard();

    let stagedCourses = [];

    document.getElementById('addCourseBtn').addEventListener('click', () => {
        const codeInput = document.getElementById('code');
        const nameInput = document.getElementById('name');
        const creditsInput = document.getElementById('credits');
        const markInput = document.getElementById('mark');

        if (!codeInput.value || !nameInput.value || !creditsInput.value || !markInput.value) {
            alert('Please fill out all course fields before adding.');
            return;
        }

        const course = {
            code: codeInput.value,
            name: nameInput.value,
            credits: parseInt(creditsInput.value),
            mark: parseFloat(markInput.value)
        };

        stagedCourses.push(course);

        // Update table UI
        document.getElementById('stagingContainer').style.display = 'block';
        document.getElementById('submitSemesterBtn').style.display = 'block';
        
        const tbody = document.getElementById('stagedCoursesBody');
        tbody.innerHTML += `
            <tr>
                <td>${course.code}</td>
                <td>${course.name}</td>
                <td>${course.credits}</td>
                <td>${course.mark}</td>
            </tr>
        `;

        // Clear inputs for the next course
        codeInput.value = '';
        nameInput.value = '';
        creditsInput.value = '';
        markInput.value = '';
        codeInput.focus();
    });

    document.getElementById('resultForm').addEventListener('submit', async (e) => {
        e.preventDefault();
        
        if (stagedCourses.length === 0) {
            alert('Please add at least one course.');
            return;
        }

        const payload = {
            level: document.getElementById('level').value,
            semester: document.getElementById('semester').value,
            courses: stagedCourses
        };

        const btn = document.getElementById('submitSemesterBtn');
        btn.textContent = 'Saving...';

        try {
            const response = await fetch('/api/semester', {
                method: 'POST',
                headers: { 'Content-Type': 'application/json' },
                body: JSON.stringify(payload)
            });
            
            if(response.ok) {
                e.target.reset();
                stagedCourses = [];
                document.getElementById('stagedCoursesBody').innerHTML = '';
                document.getElementById('stagingContainer').style.display = 'none';
                document.getElementById('submitSemesterBtn').style.display = 'none';
                loadDashboard();
            }
        } catch (error) {
            console.error('Error adding result:', error);
        } finally {
            btn.textContent = 'Submit Entire Semester';
        }
    });
});

async function loadDashboard() {
    try {
        const response = await fetch('/api/dashboard');
        const data = await response.json();
        
        document.getElementById('studentInfo').innerHTML = `<strong>${data.name}</strong> • ${data.program}`;
        document.getElementById('cwaValue').textContent = data.cwa;
        
        const semList = document.getElementById('semesterList');
        semList.innerHTML = '<h3>Recent Semesters</h3>';
        
        data.semesters.forEach(s => {
            semList.innerHTML += `
                <div class="sem-item">
                    <span>${s.level} - ${s.semester}</span>
                    <strong style="color: var(--accent)">SWA: ${s.swa}</strong>
                </div>
            `;
        });
        
    } catch (error) {
        console.error('Failed to load dashboard:', error);
    }
}
